package com.invoice.disp.xml;


import com.invoice.disp.usl.UslDisp;
import com.invoice.main.InvoiceData;
import com.invoice.main.Operations;
import com.invoice.main.enumeration.Tag;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;


public class XmlProcessingDisp {
    private static final Logger logger = LogManager.getLogger(XmlProcessingDisp.class);
    static final String regex = ".*[a-zA-Z].*";  // regex to check if string contains any letters
    static int patientsQuantityXml = 0;
    static Pattern pattern = Pattern.compile(regex);

    public static List<UslDisp> processZapList(String xmlFilePath) throws IOException, SQLException {
        Document xmlFile = Operations.getXmlFromLocalSystem(xmlFilePath);
        NodeList zapList = xmlFile.getElementsByTagName(Tag.ZAP.toString());
        patientsQuantityXml = zapList.getLength();
        List<UslDisp> uslList = new LinkedList<>();
        for (int i = 0; i < zapList.getLength(); i++) {
            Element zapElement = (Element) zapList.item(i);
            String idPac = ((Element) zapElement.getElementsByTagName(Tag.PACIENT.toString()).item(0)).getElementsByTagName(Tag.ID_PAC.toString()).item(0).getTextContent();
            String nPolis = ((Element) zapElement.getElementsByTagName(Tag.PACIENT.toString()).item(0)).getElementsByTagName(Tag.NPOLIS.toString()).item(0).getTextContent();
            NodeList zSlList = zapElement.getElementsByTagName(Tag.Z_SL.toString());
            uslList.addAll(processZslList(idPac, nPolis, zSlList));
        }
        return uslList;
    }

    public static List<UslDisp> processZslList(String idPac, String nPolis, NodeList zSlList) throws SQLException {
        List<UslDisp> uslList = new LinkedList<>();
        for (int i = 0; i < zSlList.getLength(); i++) {
            Element zSlElement = (Element) zSlList.item(i);
            String idCase = zSlElement.getElementsByTagName(Tag.IDCASE.toString()).item(0).getTextContent();
            NodeList slList = zSlElement.getElementsByTagName(Tag.SL.toString());
            uslList = processSlList(idCase, nPolis, idPac, slList);
        }
        return uslList;
    }

    public static List<UslDisp> processSlList(String idCase, String nPolis, String idPac, NodeList slList) throws SQLException {
        List<UslDisp> uslListSl = new ArrayList<>();
        for (int j = 0; j < slList.getLength(); j++) {
            Element slElement = (Element) slList.item(j);
            int slId = Integer.valueOf(slElement.getElementsByTagName(Tag.SL_ID.toString()).item(0).getTextContent());
            String ds1 = slElement.getElementsByTagName(Tag.DS1.toString()).item(0).getTextContent();
            double sumM = Double.parseDouble(slElement.getElementsByTagName(Tag.SUM_M.toString()).item(0).getTextContent());
            NodeList uslListInSl = slElement.getElementsByTagName(Tag.USL.toString());
            List<UslDisp> uslList = createUslList(idCase, idPac, nPolis, slId, ds1, sumM, uslListInSl);
            uslListSl.addAll(uslList);
        }
        return uslListSl;
    }

    public static List<UslDisp> createUslList(String idCase, String idPac, String nPolis, int slId, String ds1, double sumM, NodeList uslListInSl) throws SQLException {
        List<UslDisp> uslList = new ArrayList<>();
        String RTY;
        String lpu1;
        String structuralUnit = "";
        for (int x = 0; x < uslListInSl.getLength(); x++) {
            Element usl = (Element) uslListInSl.item(x);
            NodeList commentuList = usl.getElementsByTagName(Tag.COMENTU.toString());
            RTY = usl.getElementsByTagName(Tag.RTY.toString()).item(0).getTextContent();
            lpu1 = usl.getElementsByTagName(Tag.LPU_1.toString()).item(0).getTextContent();
            String comentu = (commentuList.getLength() == 0) ? "" : commentuList.item(0).toString();
            String otd = "Отделение: 070151" + (structuralUnit.contains(InvoiceData.getFilial()) ? " Диспансеризация " + InvoiceData.getFilial() : " Диспансеризация " + InvoiceData.getHeadMedicalOrganization());
            String nmy = usl.getElementsByTagName(Tag.NM_Y.toString()).item(0).getTextContent();
            if (pattern.matcher(nmy).matches()) {
                continue;
            }
            LocalDate dateOut = LocalDate.parse(usl.getElementsByTagName(Tag.DATE_OUT.toString()).item(0).getTextContent());
            String nameUsl = Operations.getNameUsl(nmy);
            double tarif = Double.parseDouble(usl.getElementsByTagName(Tag.TARIF.toString()).item(0).getTextContent());
            String sumVusl = usl.getElementsByTagName(Tag.SUMV_USL.toString()).item(0).getTextContent();
            uslList.add(new UslDisp(idCase, idPac, nPolis, ds1, dateOut, slId, lpu1, otd, RTY, nmy, nameUsl, tarif, sumM, comentu, sumVusl));
        }
        return uslList;
    }


    public static List<UslDisp> createUslListForRegistry(List<UslDisp> uslList) {
        return uslList.stream().filter(u -> {
            String nameUsl = u.getNameUsl();
             return u.getSumM() > 0.0 && nameUsl.startsWith(UslDisp.getDispService().getName());
        }).collect(Collectors.toList());
    }


}

