package com.invoice.osn_onko_inogorod.verification;

import com.invoice.main.InvoiceData;
import com.invoice.main.enumeration.Tag;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.osn_onko_inogorod.xls.PerCapita;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.text.DecimalFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

public class TableVerification {
    private static final Logger logger = LogManager.getLogger(TableVerification.class);
    private static AtomicReference<Double> sumVxml = new AtomicReference<>(0.00);
    private static AtomicReference<Double> sumVxls = new AtomicReference<>(0.00);
    private static AtomicReference<Double> sumPodXml = new AtomicReference<>(0.00);

    private static AtomicReference<Double> sumPodDopXml = new AtomicReference<>(0.00);
    private static AtomicReference<Double> sumFapXml = new AtomicReference<>(0.00);
    private static AtomicReference<Double> sumUxml = new AtomicReference<>(0.00);
    private static AtomicReference<Double> sumUxls = new AtomicReference<>(0.00);

    private static DecimalFormat df = new DecimalFormat("#.##");

    public synchronized static void setSumVxml(double summaV) {
        sumVxml.set(summaV);
    }

    public synchronized static double getSumVxml() {
        return sumVxml.get();
    }

    public synchronized static void setSumPodXml(double s) {
        sumPodXml.set(s);
    }

    public synchronized static double getSumPodXml() {
        return sumPodXml.get();
    }

    public synchronized static void setSumPodDopXml(double s) {
        sumPodDopXml.set(s);
    }

    public synchronized static double getSumPodDopXml() {
        return sumPodDopXml.get();
    }


    public synchronized static void setSumFapXml(double s) {
        sumFapXml.set(s);
    }

    public synchronized static double getSumFapXml() {
        return sumFapXml.get();
    }

    public synchronized static void setSumUxml(double s) {
        sumUxml.set(s);
    }

    public synchronized static double getSumUxml() {
        return sumUxml.get();
    }

    public synchronized static void addToSumVxls(double sumFilial) {
        sumVxls.updateAndGet(x -> x + sumFilial);
    }

    public synchronized static void resetToZeroSumVxls() {
        sumVxls.set(0.0);
    }


    public synchronized static double getSumVxls() {
        return sumVxls.get();
    }


    public synchronized static void setSumUxls(double u) {
        sumUxls.set(u);
    }

    public synchronized static double getSumUxls() {
        return sumUxls.get();
    }

    public synchronized static void resetToZeroSumUxls() {
        sumUxls.set(0.0);
    }


    public static String verifySums() {
        logger.info("public static String verifySums()");
        StringBuilder message = new StringBuilder("");
        if (PerCapita.getHmPerCapita(InvoiceData.getXmlFileTitlePrefix())) {
            message.append(verifySumVHmPerCapita());
            message.append(verifySumUHmPerCapita());
        } else message.append(verifySumVHmCmRmCr());
        return message.toString();
    }

    public synchronized static String verifySumVHmPerCapita() {
        logger.info("public synchronized static String verifySumVHmPerCapita()");
        String message = "";
        double sumVxml = Double.parseDouble(df.format(getSumVxml()).replace(",", "."));
        double sumVxls = Double.parseDouble(df.format(getSumPodXml() + getSumPodDopXml() + getSumFapXml() + getSumUxls()).replace(",", "."));
        if (sumVxml != sumVxls)
            message = "\n" + Tag.SUMMAV + " по файлу .xml не соответствует сумме " + Tag.SUMMAV + " по .xls";
        return message;
    }

    public synchronized static String verifySumVHmCmRmCr() {
        logger.info("public synchronized static String verifySumVHmCmRmCr()");
        String message = "";
        double sumVxml = Double.parseDouble(df.format(getSumVxml()).replace(",", "."));
        double sumVxls = Double.parseDouble(df.format(getSumVxls()).replace(",", "."));
        if (sumVxml != sumVxls)
            message = "\n" + Tag.SUMMAV + " по файлу .xml не соответствует сумме " + Tag.SUMMAV + " по .xls";
        return message;
    }


    public synchronized static String verifySumUHmPerCapita() {
        logger.info("public synchronized static String verifySumUHmPerCapita() ");
        String message = "";
        double sumUxml = Double.parseDouble(df.format(getSumUxml()).replace(",", "."));
        double sumUxls = Double.parseDouble(df.format(getSumUxls()).replace(",", "."));
        if (sumUxml != sumUxls)
            message = "\n" + Tag.SUM_U + " по файлу .xml не соответствует сумме " + Tag.SUM_U + " по .xls";
        return message;
    }


    public synchronized static void addToSumUxls(Department department, double sumFilial) {
        logger.info("public synchronized static void addToSumUxls(Department department, double sumFilial)");
        if (department.equals(Department.CLINIC_URGENT) || department.equals(Department.HOSPITAL)
                || department.equals(Department.DAY_HOSPITAL_BY_CLINIC) || department.equals(Department.DAY_HOSPITAL_BY_HOSPITAL) ||
                department.equals(Department.STOMATOLOGY) || department.equals(Department.DIAGNOSTICS) ||
                department.equals(Department.DISPENSARY_OBSERVATION))
            sumUxls.updateAndGet(x -> x + sumFilial);
    }

    public static String verifyUslSumNotPerCapita(Department department, String nmy, Optional<Double> tarif, int uslQuantity, double sumUsl, int sumVnullCount) {
        logger.info("public static String verifyUslSumNotPerCapita(Department department, String nmy, Optional<Double> tarif, int uslQuantity, double sumUsl, int sumVnullCount)");
        String message = "";
        if (tarif.get() * (double) (uslQuantity - sumVnullCount) != sumUsl) {
            message = "\nВ счете-фактуре в подразделении " + department.getName() + " по услуге " + nmy + " общая сумма не совпадает с произведением тарифа на количество услуг за минусом нулевых";
        }
        return message;
    }

    public static String verifyUslSumPerCapita(Department department, String nmy, double sumUsl) {
        logger.info("public static String verifyUslSumPerCapita(Department department, String nmy, double sumUsl)");
        String message = "";
        if (sumUsl != 0.00) {
            message = "\nВ счете-фактуре в подразделении " + department.getName() + " по услуге " + nmy + " общая сумма должна быть равна нулю";
        }
        return message;
    }

    public static void setVerificationSumsXml(Document xmlFileNode) {
        logger.info("public static void setVerificationSumsXml(Document xmlFileNode)");
        resetSums();
        Double sumV = Double.valueOf(((Element) xmlFileNode.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.SUMMAV.toString()).item(0).getTextContent());
        setSumVxml(sumV);
        if (PerCapita.getHmPerCapita(InvoiceData.getXmlFileTitlePrefix())) {
            Double sumPod = Double.valueOf(((Element) xmlFileNode.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.SUM_POD.toString()).item(0).getTextContent());
            Double sumPodDop;
            if (((Element) xmlFileNode.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.SUM_POD_DOP.toString()).getLength() != 0) {
                sumPodDop = Double.valueOf(((Element) xmlFileNode.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.SUM_POD_DOP.toString()).item(0).getTextContent());
                setSumPodDopXml(sumPodDop);
            }
            Double sumFap = Double.valueOf(((Element) xmlFileNode.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.SUM_FAP.toString()).item(0).getTextContent());
            Double sumU = Double.valueOf(((Element) xmlFileNode.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.SUM_U.toString()).item(0).getTextContent());
            setSumPodXml(sumPod);
            setSumFapXml(sumFap);
            setSumUxml(sumU);
        }
    }

    public static void resetSums() {
        setSumVxml(0);
        setSumPodDopXml(0);
        setSumFapXml(0);
        setSumUxml(0);
    }

    public static void setVerificationSumsXls(Department department, double sumDepartmentTotal) {
        logger.info("public static void setVerificationSumsXls(Department department, double sumDepartmentTotal)");
        boolean hmPerCapita = PerCapita.getHmPerCapita(InvoiceData.getXmlFileTitlePrefix());
        boolean cmPerCapita = PerCapita.getCmPerCapita(InvoiceData.getXmlFileTitlePrefix());
        boolean rmPerCapita = PerCapita.getRmPerCapita(InvoiceData.getXmlFileTitlePrefix());
        boolean crPerCapita = PerCapita.getCrPerCapita(InvoiceData.getXmlFileTitlePrefix());
        if (hmPerCapita && !department.equals(Department.CLINIC_VISITING)) {
            addToSumUxls(department, sumDepartmentTotal);
        } else if (cmPerCapita || rmPerCapita || crPerCapita || !InvoiceData.getPerCapitaStandard()) {
            addToSumVxls(sumDepartmentTotal);
        }
    }

    public static String verifyUslSum(Department department, String nmy, Optional<Double> tarif, int uslQuantity,
                                      int sumVnullCount, double sumUsl) {
        logger.info("public static String verifyUslSum(Department department, String nmy, Optional<Double> tarif, int uslQuantity,\nint sumVnullCount, double sumUsl)");
        String message = "";
        String xmlFileTitlePrefix = InvoiceData.getXmlFileTitlePrefix();
        if (InvoiceData.getPerCapitaStandard() && (xmlFileTitlePrefix.equals(XmlPrefix.HM.getName()) || xmlFileTitlePrefix.equals(XmlPrefix.CM.getName()))
                && (department.equals(Department.CLINIC_VISITING) || department.equals(Department.FAPS)))
            message = verifyUslSumPerCapita(department, nmy, sumUsl);
        else
            message = verifyUslSumNotPerCapita(department, nmy, tarif, uslQuantity, sumUsl, sumVnullCount);

        return message;
    }

}
