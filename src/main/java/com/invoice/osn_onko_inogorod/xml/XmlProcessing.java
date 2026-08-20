package com.invoice.osn_onko_inogorod.xml;

import com.invoice.main.InvoiceData;
import com.invoice.main.Operations;
import com.invoice.main.enumeration.Tag;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.osn_onko_inogorod.usl.Usl;
import com.invoice.osn_onko_inogorod.usl.UslSt;
import com.invoice.osn_onko_inogorod.usl.UslVisUrgConsStomFapsDiagnDisp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.util.*;
import java.util.regex.Pattern;

/**
 * МРБ
 * createUslList, line 112 корректировка
 */
public class XmlProcessing {
    private static final Logger logger = LogManager.getLogger(XmlProcessing.class);
    private static List<String> pacientsList = new LinkedList<>();
    private static int patientsQuantity = 0;
    private static int slQuantity = 0;
    private static int uslQuantity = 0;
    private static int ksgKpgQuantity = 0;
    private static int operations = 0;
    private static int operationsQuantity = 0;
    private static List<Usl> listVisiting = new LinkedList<>();
    private static List<Usl> listUrgent = new LinkedList<>();
    private static List<Usl> listConsulting = new LinkedList<>();
    private static List<Usl> listHospital = new LinkedList<>();
    private static List<Usl> listDayHospitalByHospital = new LinkedList<>();
    private static List<Usl> listDayHospitalByClinic = new LinkedList<>();
    private static List<Usl> listStomatology = new LinkedList<>();
    private static List<Usl> listFaps = new LinkedList<>();
    private static List<Usl> listDiagnostics = new LinkedList<>();
    private static List<Usl> listDispensaryObservation = new LinkedList<>();
    private static final String GROUPING_KSG_KPG_BY_N_KSG_PODR = "Услуга KSG_KPG %s IDCASE %s не соответствует критериям разделения услуг. Необходимо проверить N_KSG, PODR услуги\n";
    private static final String GROUPING_USL_BY_NM_Y_PODR = "Услуга USL c RTY %s IDCASE %s не соответствует критериям разделения услуг. Необходимо проверить NM_Y, PODR услуги\n";
    private static final String regex = ".*[a-zA-Z].*";  // regex to check if string contains any letters
    public static Pattern pattern = Pattern.compile(regex);

    static void clearLists() {
        pacientsList.clear();
        listVisiting.clear();
        listUrgent.clear();
        listConsulting.clear();
        listHospital.clear();
        listDayHospitalByHospital.clear();
        listDayHospitalByClinic.clear();
        listStomatology.clear();
        listFaps.clear();
        listDiagnostics.clear();
        listDispensaryObservation.clear();
    }

    static void resetParameters() {
        patientsQuantity = 0;
        slQuantity = 0;
        uslQuantity = 0;
        ksgKpgQuantity = 0;
        operations = 0;
        operationsQuantity = 0;
    }

    public static void setPatientsQuanity(int patientsQnt) {
        patientsQuantity = patientsQnt;
    }

    public static int getPatientsQuanity() {
        return patientsQuantity;
    }

    public static void setSlQuanity(int slQnt) {
        slQuantity = slQnt;
    }

    public static int getSlQuanity() {
        return slQuantity;
    }

    public static void setUslQuantity(int serviceQnt) {
        uslQuantity = serviceQnt;
    }

    public static int getUslQuantity() {
        return uslQuantity;
    }

    public static void setUslQuanity(int uslQnt) {
        uslQuantity = uslQnt;
    }

    public static int getOperationQuanity() {
        return operationsQuantity;
    }

    public static void setKsgKpgQuanity(int ksgQnt) {
        ksgKpgQuantity = ksgQnt;
    }

    public static int getKsgKpgQuanity() {
        return ksgKpgQuantity;
    }

    public static boolean verifyVisitingUsl(String otd, String nmy) {
        return (otd.startsWith("030") || otd.startsWith("130") || otd.equals("070003") || otd.equals("070152") || otd.equals("170151")) && (nmy.startsWith("001") || nmy.startsWith("101")) && nmy.charAt(3) != '5'
                && nmy.charAt(3) != '2' && nmy.charAt(3) != '7';
    }

    public static boolean verifyUrgentUsl(String otd, String nmy) {
        return (otd.startsWith("030") || otd.startsWith("130")) && nmy.charAt(3) == '5';
    }

    public static boolean verifyConsultingUsl(String otd, String nmy) {
        return (otd.startsWith("030") || otd.startsWith("130")) && nmy.charAt(3) == '2';
    }

    public static boolean verifyHospitalKsg(String otd, String nKsg) {
        return nKsg.startsWith("st") && (otd.startsWith("010") || otd.startsWith("110"));
    }

    public static boolean verifyDayHospitalByClinicKsg(String otd, String nKsg) {
        return nKsg.startsWith("ds") && (otd.startsWith("020") || otd.startsWith("120"));
    }

    public static boolean verifyDayHospitalByHospitalKsg(String otd, String nKsg) {
        return nKsg.startsWith("ds") && (otd.startsWith("021") || otd.startsWith("121"));
    }

    public static boolean verifyStomatologyUsl(String otd) {
        return (otd.equals("050067") || otd.equals("050171") || otd.equals("050089") || otd.equals("050090"));
    }

    public static boolean verifyFapUsl(String otd) {
        return otd.equals("070042");
    }

    public static boolean verifyDiagnosticsUsl(String nmy) {
        return nmy.startsWith("02");
    }

    public static boolean verifyDispObsUsl(String otd, String nmy) {
        return (otd.startsWith("030") || otd.startsWith("132")) && !verifyVisitingUsl(otd, nmy) && !verifyUrgentUsl(otd, nmy) && !verifyConsultingUsl(otd, nmy) && !verifyDiagnosticsUsl(nmy);
    }

    public static List<Usl> getListVisiting() {
        return listVisiting;
    }

    public static List<Usl> getListUrgent() {
        return listUrgent;
    }

    public static List<Usl> getListConsulting() {
        return listConsulting;
    }

    public static List<Usl> getListHospital() {
        return listHospital;
    }

    public static List<Usl> getListDayHospitalByHospital() {
        return listDayHospitalByHospital;
    }

    public static List<Usl> getListDayHospitalByClinic() {
        return listDayHospitalByClinic;
    }

    public static List<Usl> getListStomatology() {
        return listStomatology;
    }

    public static List<Usl> getListFaps() {
        return listFaps;
    }

    public static List<Usl> getListDiagnostics() {
        return listDiagnostics;
    }

    public static List<Usl> getListDispensaryObservation() {
        return listDispensaryObservation;
    }

    public static StringBuilder processZapList(String xmlFilePath) {
        logger.info("public static StringBuilder processZapList(String xmlFilePath)");
        StringBuilder stringBuilder = new StringBuilder("");
        Document xmlFile = Operations.getXmlFromLocalSystem(xmlFilePath);
        NodeList zapList = xmlFile.getElementsByTagName(Tag.ZAP.toString());
        clearLists();
        resetParameters();
        stringBuilder.append(processZapList(InvoiceData.getCodeMo(), zapList));
        assert (operations == operationsQuantity);
        logger.info("OperationsQuantity: " + operationsQuantity);
        return stringBuilder;
    }

    public static String processZapList(String codeMo, NodeList zapList) {
        StringBuilder stringBuilder = new StringBuilder("");
        for (int i = 0; i < zapList.getLength(); i++) {
            Element zapElement = (Element) zapList.item(i);
            String idPac = ((Element) zapElement.getElementsByTagName(Tag.PACIENT.toString()).item(0)).getElementsByTagName(Tag.ID_PAC.toString()).item(0).getTextContent();
            NodeList zSlList = zapElement.getElementsByTagName(Tag.Z_SL.toString());
            String idCase = ((Element) zSlList.item(0)).getElementsByTagName(Tag.IDCASE.toString()).item(0).getTextContent();
            NodeList slList = ((Element) zSlList.item(0)).getElementsByTagName(Tag.SL.toString());
            slQuantity += slList.getLength();
            String forPom = ((Element) zapElement.getElementsByTagName(Tag.Z_SL.toString()).item(0)).
                    getElementsByTagName(Tag.FOR_POM.toString()).item(0).getTextContent();
            String idsp = ((Element) zSlList.item(0)).getElementsByTagName(Tag.IDSP.toString()).item(0).getTextContent();
            pacientsList.add(idPac);
            stringBuilder.append(processSlList(codeMo, idPac, slList, forPom, idsp, idCase));
        }
        setPatientsQuanity((int) pacientsList.stream().distinct().count());
        return stringBuilder.toString();
    }

    public static String processSlList(String codeMo, String idPac, NodeList slList, String forPom, String idsp, String idCase) {
        StringBuilder stringBuilder = new StringBuilder("");
        for (int j = 0; j < slList.getLength(); j++) {
            Element slElement = (Element) slList.item(j);
            int slId = Integer.parseInt(slElement.getElementsByTagName(Tag.SL_ID.toString()).item(0).getTextContent());
            String otd = slElement.getElementsByTagName(Tag.PODR.toString()).item(0).getTextContent();
            NodeList pCelNodeList = slElement.getElementsByTagName(Tag.P_CEL.toString());
            String pCel = pCelNodeList.getLength() != 0 ? pCelNodeList.item(0).getTextContent() : "";
            String nameOtd = Operations.getOtdNameMapT002().get(otd);
            NodeList ds1InSl = slElement.getElementsByTagName(Tag.DS1.toString());
            NodeList ksgListInSl = slElement.getElementsByTagName(Tag.KSG_KPG.toString());
            ksgKpgQuantity += ksgListInSl.getLength();
            NodeList uslListInSl = slElement.getElementsByTagName(Tag.USL.toString());
            if (ksgListInSl.getLength() == 0)
                uslQuantity += uslListInSl.getLength();
            else if (ksgListInSl.getLength() > 0 && uslListInSl.getLength() > 0)
                operations += uslListInSl.getLength();
            String ds1 = (codeMo.equals("600039")) ? ds1InSl.item(0).getTextContent() : "";
            String lpu1;
            if (uslListInSl.getLength() != 0) {
                createUslList(idPac, idCase, slId, pCel, otd, nameOtd, forPom, idsp, uslListInSl);
            }
            if (ksgListInSl.getLength() != 0) {
                lpu1 = slElement.getElementsByTagName(Tag.LPU_1.toString()).item(0).getTextContent();
                stringBuilder.append(createKsgList(idPac, idCase, slId, ds1, lpu1, otd, nameOtd, slElement, forPom, idsp, ksgListInSl));
            }
        }
        return stringBuilder.toString();
    }

    public static void createUslList(String idPac, String idCase, int slId, String pCel, String otd, String nameOtd, String forPom, String idsp, NodeList uslListInSl) {
        for (int x = 0; x < uslListInSl.getLength(); x++) {
            Element usl = (Element) uslListInSl.item(x);
            String nmy = usl.getElementsByTagName(Tag.NM_Y.toString()).item(0).getTextContent();
            if (pattern.matcher(nmy).matches()) {
                operationsQuantity++;
                continue;
            }
            String lpu_1 = usl.getElementsByTagName(Tag.LPU_1.toString()).item(0).getTextContent();
            String RTY = usl.getElementsByTagName(Tag.RTY.toString()).item(0).getTextContent();
            String nameUsl = Operations.getUslNameMapT009().get(nmy);
            double kolUsl = Double.parseDouble(usl.getElementsByTagName(Tag.KOL_USL.toString()).item(0).getTextContent());
            double tarif = 0.0;
            double uetPerUnit = 0.0;
            double sumVusl = Double.parseDouble(usl.getElementsByTagName(Tag.SUMV_USL.toString()).item(0).getTextContent());
            fillInUslLists(otd, nmy, usl, tarif, idPac, idCase, slId, lpu_1, pCel, nameOtd, sumVusl, RTY, nameUsl, kolUsl, forPom, idsp, uetPerUnit);
        }
    }

    public static String fillInUslLists(String otd, String nmy, Element usl, double tarif, String idPac, String idCase,
                                        int slId, String lpu_1, String pCel, String nameOtd, double sumVusl, String RTY,
                                        String nameUsl, double kolUsl, String forPom, String idsp, double uetPerUnit) {
        StringBuilder stringBuilder = new StringBuilder("");
        HashMap<String, String> tarifs = Operations.getTarifsMap();
        if (verifyVisitingUsl(otd, nmy)) {
            NodeList tarifList = usl.getElementsByTagName(Tag.TARIF.toString());
            if (tarifList.getLength() != 0) {
                tarif = Double.parseDouble(tarifList.item(0).getTextContent());
            } else {
                tarif = Double.parseDouble(tarifs.get(nmy));
            }
            listVisiting.add(new UslVisUrgConsStomFapsDiagnDisp(idPac, idCase, lpu_1, slId, pCel, otd, nameOtd, idsp, sumVusl, RTY, nmy, nameUsl, kolUsl, tarif, forPom, uetPerUnit));
        } else if (verifyUrgentUsl(otd, nmy)) {
            tarif = Double.parseDouble(tarifs.get(nmy).replace(",", "."));
            listUrgent.add(new UslVisUrgConsStomFapsDiagnDisp(idPac, idCase, lpu_1, slId, pCel, otd, nameOtd, idsp, sumVusl, RTY, nmy, nameUsl, kolUsl, tarif, forPom, uetPerUnit));
        } else if (verifyConsultingUsl(otd, nmy)) {
            tarif = Double.parseDouble(tarifs.get(nmy));
            listConsulting.add(new UslVisUrgConsStomFapsDiagnDisp(idPac, idCase, lpu_1, slId, pCel, otd, nameOtd, idsp, sumVusl, RTY, nmy, nameUsl, kolUsl, tarif, forPom, uetPerUnit));
        } else if (verifyStomatologyUsl(otd)) {
            uetPerUnit = Double.parseDouble(Operations.getUslUetMapT006().get(nmy));
            listStomatology.add(new UslVisUrgConsStomFapsDiagnDisp(idPac, idCase, lpu_1, slId, pCel, otd, nameOtd, idsp, sumVusl, RTY, nmy, nameUsl, kolUsl, tarif, forPom, uetPerUnit));
        } else if (verifyFapUsl(otd)) {
            NodeList tarifList = usl.getElementsByTagName(Tag.TARIF.toString());
            if (tarifList.getLength() != 0)
                tarif = Double.parseDouble((tarifList.item(0)).getTextContent());
            else tarif = Double.parseDouble(tarifs.get(nmy));
            listFaps.add(new UslVisUrgConsStomFapsDiagnDisp(idPac, idCase, lpu_1, slId, pCel, otd, nameOtd, idsp, sumVusl, RTY, nmy, nameUsl, kolUsl, tarif, forPom, uetPerUnit));
        } else if (verifyDiagnosticsUsl(nmy)) {
            tarif = Double.parseDouble(tarifs.get(nmy).replace(",", "."));
            listDiagnostics.add(new UslVisUrgConsStomFapsDiagnDisp(idPac, idCase, lpu_1, slId, pCel, otd, nameOtd, idsp, sumVusl, RTY, nmy, nameUsl, kolUsl, tarif, forPom, uetPerUnit));
        } else if (verifyDispObsUsl(otd, nmy)) {
            tarif = Double.parseDouble(tarifs.get(nmy).replace(",", "."));
            listDispensaryObservation.add(new UslVisUrgConsStomFapsDiagnDisp(idPac, idCase, lpu_1, slId, pCel, otd, nameOtd, idsp, sumVusl, RTY, nmy, nameUsl, kolUsl, tarif, forPom, uetPerUnit));
        } else {
            stringBuilder.append(String.format(GROUPING_USL_BY_NM_Y_PODR, RTY, idCase));
        }
        return stringBuilder.toString();
    }

    public static String createKsgList(String idPac, String idCase, int slId, String ds1, String lpu1, String otd, String nameOtd, Element slElement, String forPom, String idsp, NodeList ksgListInZap) {
        StringBuilder stringBuilder = new StringBuilder("");
        for (int x = 0; x < ksgListInZap.getLength(); x++) {
            String nKsg = ((Element) ksgListInZap.item(x)).
                    getElementsByTagName(Tag.N_KSG.toString()).item(0).getTextContent();
            Department department = (verifyHospitalKsg(otd, nKsg)) ? Department.HOSPITAL : verifyDayHospitalByClinicKsg(otd, nKsg) ?
                    Department.DAY_HOSPITAL_BY_CLINIC : verifyDayHospitalByHospitalKsg(otd, nKsg) ? Department.DAY_HOSPITAL_BY_HOSPITAL : null;
            int kd = Integer.parseInt(slElement.getElementsByTagName(Tag.KD.toString()).item(0).getTextContent());
            double sumM = Double.parseDouble(slElement.getElementsByTagName(Tag.SUM_M.toString()).item(0).getTextContent());
            UslSt usl = new UslSt(idPac, idCase, lpu1, slId, otd, nameOtd, idsp, sumM, nKsg, forPom, ds1, kd);
            if (department != null) {
                if (department.equals(Department.HOSPITAL))
                    listHospital.add(usl);
                else if (department.equals(Department.DAY_HOSPITAL_BY_CLINIC))
                    listDayHospitalByClinic.add(usl);
                else if (department.equals(Department.DAY_HOSPITAL_BY_HOSPITAL))
                    listDayHospitalByHospital.add(usl);
            } else {
                stringBuilder.append(String.format(GROUPING_KSG_KPG_BY_N_KSG_PODR, nKsg, idCase));
            }
        }
        return stringBuilder.toString();
    }
}

