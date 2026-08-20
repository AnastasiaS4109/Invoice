package com.invoice.osn_onko_inogorod.verification;

import com.invoice.main.InvoiceData;
import com.invoice.main.enumeration.Tag;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.osn_onko_inogorod.xml.XmlProcessing;
import java.util.ArrayList;

public class XmlValuesVerification {
    public static String IN_DEPARTMENT = "В подразделении ";
    public static String VALUE = " значение ";
    public static String MUST_BE = " должно быть ";
    public static String IN_RANGE = "в диапазоне ";
    public static String N_KSG = "nKsg";
    private static ArrayList<String> idspVisiting = new ArrayList<>();
    private static ArrayList<String> idspUrgent = new ArrayList<>();
    private static ArrayList<String> idspConsulting = new ArrayList<>();
    private static ArrayList<String> idspHospital = new ArrayList<>();
    private static ArrayList<String> idspDayHospitalByHospital = new ArrayList<>();
    private static ArrayList<String> idspDayHospitalByClinic = new ArrayList<>();
    private static ArrayList<String> idspStomatology = new ArrayList<>();
    private static ArrayList<String> idspFaps = new ArrayList<>();
    private static ArrayList<String> idspDiagnostics = new ArrayList<>();
    private static ArrayList<String> idspDispensaryObservation = new ArrayList<>();
    private static ArrayList<String> pCelVisiting = new ArrayList<>();
    private static ArrayList<String> pCelUrgent = new ArrayList<>();
    private static ArrayList<String> pCelConsulting = new ArrayList<>();
    private static ArrayList<String> pCelStomatology = new ArrayList<>();
    private static ArrayList<String> pCelFaps = new ArrayList<>();
    private static ArrayList<String> pCelDiagnostics = new ArrayList<>();
    private static ArrayList<String> pCelDispensaryObservation = new ArrayList<>();

    public static void clearIdspLists() {
        idspVisiting.clear();
        idspUrgent.clear();
        idspConsulting.clear();
        idspHospital.clear();
        idspDayHospitalByHospital.clear();
        idspDayHospitalByClinic.clear();
        idspStomatology.clear();
        idspFaps.clear();
        idspDiagnostics.clear();
        idspDispensaryObservation.clear();
    }

    public static void clearPcelLists() {
        pCelVisiting.clear();
        pCelUrgent.clear();
        pCelConsulting.clear();
        pCelStomatology.clear();
        pCelFaps.clear();
        pCelDiagnostics.clear();
        pCelDispensaryObservation.clear();
    }


    public static String verifyIdspPcelUsl(String idCase, String idsp, String pCel, String otd, String nmy, String RTY) {
          StringBuilder error = new StringBuilder("");
        if (XmlProcessing.verifyVisitingUsl(otd, nmy)) {
            if (!idsp.equals("*"))
                if (!verifyValue(idsp, idspVisiting))
                    error.append(IN_DEPARTMENT + "'" + Department.CLINIC_VISITING.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspVisiting + "\n");
            if (!pCel.equals("*"))
                if (!verifyValue(pCel, pCelVisiting))
                    error.append(IN_DEPARTMENT + "'" + Department.CLINIC_VISITING.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.P_CEL + MUST_BE + IN_RANGE + pCelVisiting + "\n");
        }
        if (XmlProcessing.verifyUrgentUsl(otd, nmy)) {
            if (!idsp.equals("*"))
                if (!verifyValue(idsp, idspUrgent)) {
                    error.append(IN_DEPARTMENT + "'" + Department.CLINIC_URGENT.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspUrgent + "\n ");
                }
            if (!pCel.equals("*"))
                if (!verifyValue(pCel, pCelUrgent)) {
                    error.append(IN_DEPARTMENT + "'" + Department.CLINIC_URGENT.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.P_CEL + MUST_BE + IN_RANGE + IN_RANGE + pCelUrgent + "\n");
                }
        }

        if (XmlProcessing.verifyConsultingUsl(otd, nmy)) {
            if (!idsp.equals("*"))
                if (!verifyValue(idsp, idspConsulting)) {
                    error.append(IN_DEPARTMENT + "'" + Department.CLINIC_CONSULTING.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspConsulting + "\n ");
                }
            if (!pCel.equals("*"))
                if (!verifyValue(pCel, pCelConsulting)) {
                    error.append(IN_DEPARTMENT + "'" + Department.CLINIC_CONSULTING.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.P_CEL + MUST_BE + IN_RANGE + IN_RANGE + pCelConsulting + "\n");
                }
        }
        if (XmlProcessing.verifyStomatologyUsl(otd)) {
            if (!idsp.equals("*"))
                if (!verifyValue(idsp, idspStomatology)) {
                    error.append(IN_DEPARTMENT + "'" + Department.STOMATOLOGY.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspStomatology + "\n");
                }
            if (!pCel.equals("*")) {
                if (!verifyValue(pCel, pCelStomatology)) {
                    error.append(IN_DEPARTMENT + "'" + Department.STOMATOLOGY.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.P_CEL + MUST_BE + IN_RANGE + pCelStomatology + "\n");
                }
            }
        }
        if (XmlProcessing.verifyFapUsl(otd)) {
            if (!idsp.equals("*"))
                if (!verifyValue(idsp, idspFaps)) {
                    error.append(IN_DEPARTMENT + "'" + Department.FAPS.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspFaps + "\n");
                }
            if (!pCel.equals("*"))
                if (!verifyValue(pCel, pCelFaps)) {
                    error.append(IN_DEPARTMENT + "'" + Department.FAPS.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.P_CEL + MUST_BE + IN_RANGE + pCelFaps + "\n");
                }
        }
        if (XmlProcessing.verifyDiagnosticsUsl(nmy)) {
            if (!idsp.equals("*"))
                if (!verifyValue(idsp, idspDiagnostics)) {
                    error.append(IN_DEPARTMENT + "'" + Department.DIAGNOSTICS.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspDiagnostics + "\n");
                }
            if (!pCel.equals("*"))
                if (!verifyValue(pCel, pCelDiagnostics)) {
                    error.append(IN_DEPARTMENT + "'" + Department.DIAGNOSTICS.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.P_CEL + MUST_BE + IN_RANGE + pCelDiagnostics + "\n");
                }
        }
        if (XmlProcessing.verifyDispObsUsl(otd, nmy)) {
            if (!idsp.equals("*"))
                if (!verifyValue(idsp, idspDispensaryObservation)) {
                    error.append(IN_DEPARTMENT + "'" + Department.DISPENSARY_OBSERVATION.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspDispensaryObservation + "\n");
                }
            if (!pCel.equals("*"))
                if (!verifyValue(pCel, pCelDispensaryObservation)) {
                    error.append(IN_DEPARTMENT + "'" + Department.DISPENSARY_OBSERVATION.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + Tag.RTY + " " + RTY
                            + VALUE + Tag.P_CEL + MUST_BE + IN_RANGE + pCelDispensaryObservation + "\n");
                }
        }
        return error.toString();
    }

    public static String verifyIdspKsg(String idCase, String idsp, String otd, String nKsg) {
         StringBuilder error = new StringBuilder("");
        if (XmlProcessing.verifyHospitalKsg(otd, nKsg) && !verifyValue(idsp, idspHospital))
            error.append(IN_DEPARTMENT + "'" + Department.HOSPITAL.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + N_KSG + " " + nKsg
                    + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspHospital + "\n");
        else if (XmlProcessing.verifyDayHospitalByHospitalKsg(otd, nKsg) && !verifyValue(idsp, idspDayHospitalByHospital))
            error.append(IN_DEPARTMENT + "'" + Department.DAY_HOSPITAL_BY_HOSPITAL.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + N_KSG + " " + nKsg
                    + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspDayHospitalByHospital + "\n");
        else if (XmlProcessing.verifyDayHospitalByClinicKsg(otd, nKsg) && !verifyValue(idsp, idspDayHospitalByClinic))
            error.append(IN_DEPARTMENT + "'" + Department.DAY_HOSPITAL_BY_CLINIC.getName() + "'" + " " + Tag.IDCASE + " " + idCase + " " + N_KSG + " " + nKsg
                    + VALUE + Tag.IDSP + MUST_BE + IN_RANGE + idspDayHospitalByClinic + "\n");
        return error.toString();
    }

    public static boolean verifyValue(String value, ArrayList<String> valueList) {
        boolean verification = false;
        for (int i = 0; i < valueList.size(); i++) {
            if (value.equals(valueList.get(i))) {
                verification = true;
                break;
            }
        }
        return verification;
    }

    public static void setIdsp() {
        XmlValuesVerification.clearIdspLists();
        String xmlFileTitlePrefix = InvoiceData.getXmlFileTitlePrefix();
        if (InvoiceData.getPerCapitaStandard()) {
            if (xmlFileTitlePrefix.equals(XmlPrefix.HM.getName()) || xmlFileTitlePrefix.equals(XmlPrefix.CM.getName())) {
                idspVisiting.add("31");
                idspFaps.add("25");
            } else if (xmlFileTitlePrefix.equals(XmlPrefix.RM.getName()) || xmlFileTitlePrefix.equals(XmlPrefix.CR.getName())) {
                idspVisiting.add("29");
                idspVisiting.add("30");
                idspFaps.add("29");
            }
        } else {
            idspVisiting.add("29");
            idspVisiting.add("30");
            idspFaps.add("29");
        }
        idspUrgent.add("29");
        idspConsulting.add("29");
        idspHospital.add("33");
        idspDayHospitalByHospital.add("33");
        idspDayHospitalByClinic.add("33");
        idspStomatology.add("28");
        idspDiagnostics.add("28");
        idspDispensaryObservation.add("29");
    }

    /**
     * 03.06 на примере H файла ПОИКБ В посещениях и обращениях ошибочно оказались три случая с P_CEL=2.6.
     * См. письмо от 3 Августа 2023 г. 15:38. Ранее значение P_CEL 2.6 было среди всех возможных значений P_CEL
     * раздела Посещения и обращения. 08.08 выяснилось, что в реестре H ОпМБ ряд услуг обозначены целью 2.6 (выдача мед. документации).
     * То есть услуг диагностики как таковых в Посещениях и обращениях быть не должно, но выдача справки возможна.
     */
    public static void setPcel() {
        XmlValuesVerification.clearPcelLists();
        pCelVisiting.add("1.0");
        pCelVisiting.add("1.3");
        pCelVisiting.add("2.1");
        pCelVisiting.add("2.3");
        pCelVisiting.add("2.6");
        pCelVisiting.add("3.0");
        pCelUrgent.add("1.1");
        pCelConsulting.add("1.0");
        pCelConsulting.add("1.3");
        pCelConsulting.add("2.1");
        pCelConsulting.add("2.6");
        pCelStomatology.add("1.1");
        pCelStomatology.add("2.1");
        pCelStomatology.add("3.0");
        pCelFaps.add("1.0");
        pCelFaps.add("1.1");
        pCelFaps.add("1.3");
        pCelFaps.add("2.1");
        pCelDiagnostics.add("2.6");
        pCelDispensaryObservation.add("1.3");
    }


}
