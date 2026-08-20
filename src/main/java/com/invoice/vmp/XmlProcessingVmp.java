package com.invoice.vmp;

import com.invoice.main.InvoiceData;
import com.invoice.osn_onko_inogorod.enumeration.StructuralUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import com.invoice.main.enumeration.Tag;
import com.invoice.main.Operations;

import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.groupingBy;

public class XmlProcessingVmp {
    private static final Logger logger = LogManager.getLogger(XmlProcessingVmp.class);
    private static List<UslVmp> listUsl = new LinkedList<>();

    public static void processZapList(String xmlFilePath) throws SQLException {
        Document xmlFile = Operations.getXmlFromLocalSystem(xmlFilePath);
        NodeList zapList = xmlFile.getElementsByTagName(Tag.ZAP.toString());
        for (int i = 0; i < zapList.getLength(); i++) {
            Element zapElement = (Element) zapList.item(i);
            String idPac = ((Element) zapElement.getElementsByTagName(Tag.PACIENT.toString()).item(0)).getElementsByTagName(Tag.ID_PAC.toString()).item(0).getTextContent();
            NodeList zSlList = zapElement.getElementsByTagName(Tag.Z_SL.toString());
            processZslList(idPac, zSlList);
        }
        ;
    }

    public static void processZslList(String idPac, NodeList zSlList) throws SQLException {
        for (int j = 0; j < zSlList.getLength(); j++) {
            Element zSlElement = (Element) zSlList.item(j);
            String idCase = zSlElement.getElementsByTagName(Tag.IDCASE.toString()).item(0).getTextContent();
            int kdZ = Integer.parseInt(zSlElement.getElementsByTagName(Tag.KD_Z.toString()).item(0).getTextContent());
            processZslSlList(idPac, idCase, zSlElement.getElementsByTagName(Tag.SL.toString()), kdZ);
        }
    }

    public static void processZslSlList(String idPac, String idCase, NodeList zSlSlList, int kdZ) throws SQLException {
        for (int j = 0; j < zSlSlList.getLength(); j++) {
            Element slElement = (Element) zSlSlList.item(j);
            String lpu1 = slElement.getElementsByTagName(Tag.LPU_1.toString()).item(0).getTextContent();
            String lpu1Name = Operations.getNameLpu1(lpu1);
            String structuralUnit = XmlProcessingVmp.defineStructuralUnitByLpu1(lpu1Name);
            String otd = slElement.getElementsByTagName(Tag.PODR.toString()).item(0).getTextContent();
            String codeKsg = slElement.getElementsByTagName(Tag.CODE_MES1.toString()).item(0).getTextContent();
            double sumM = Double.parseDouble(slElement.getElementsByTagName(Tag.SUM_M.toString()).item(0).getTextContent());
            listUsl.add(new UslVmp(idPac, idCase, structuralUnit, lpu1, otd, codeKsg, kdZ, sumM));
        }

    }

    public static String defineStructuralUnitByLpu1(String lpu1Name) {
        String structuralUnit = "";
        String filialLocation = InvoiceData.getFilial();
        String headMedicalOrganizationLocation = InvoiceData.getHeadMedicalOrganization();
        if (InvoiceData.getFilialAvailability()) {
            if (InvoiceData.lpu1NameIsFilial(InvoiceData.getCodeMo(), lpu1Name))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.HOSPITAL.getName() + ". " + filialLocation;
            else
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.HOSPITAL.getName() + ". " + headMedicalOrganizationLocation;
        } else if (!InvoiceData.getFilialAvailability()) {
            structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.HOSPITAL.getName() + ". " + headMedicalOrganizationLocation;
        }
        return structuralUnit;
    }

    public static void resetListUsl() {
        listUsl.clear();
    }

    public static List<UslVmp> getListUsl() {
        return listUsl;
    }


    public static Map<String, Map<String, List<UslVmp>>> buildUslMap(List<UslVmp> uslList) {
        logger.info("public static Map<String, Map<String, Map<String, List<UslVmp>>>> buildUslMap(List<UslVmp> uslList)");
        return uslList.stream().collect(groupingBy(UslVmp::getOtd, TreeMap::new, groupingBy(UslVmp::getCodeKsg, TreeMap::new, Collectors.toList())));
    }
}
