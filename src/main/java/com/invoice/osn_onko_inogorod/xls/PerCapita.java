package com.invoice.osn_onko_inogorod.xls;

import com.invoice.main.design.ExcelDesign;
import com.invoice.main.InvoiceData;
import com.invoice.main.enumeration.Tag;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.osn_onko_inogorod.verification.TableVerification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFSheet;

import java.util.concurrent.atomic.AtomicInteger;

public class PerCapita {
    private static final Logger logger = LogManager.getLogger(PerCapita.class);
    static int rowNrUrgentTotal;
    static int rowNrConsultingTotal;
    static int rowNrHospitalTotal;
    static int rowNrDayHospitalByHospitalTotal;
    static int rowNrDayHospitalByClinicTotal;
    static int rowNrAmbulanceTotal;
    static int rowNrStomatologyTotal;
    static int rowNrDiagnosticsTotal;
    static int rowNrDispensaryObservationTotal;

    public static int getRowNrUrgentTotal() {
        return rowNrUrgentTotal;
    }

    public static int getRowNrConsultingTotal() {
        return rowNrConsultingTotal;
    }

    public static int getRowNrHospitalTotal() {
        return rowNrHospitalTotal;
    }

    public static int getRowNrDayHospitalByHospitalTotal() {
        return rowNrDayHospitalByHospitalTotal;
    }

    public static int getRowNrDayHospitalByClinicTotal() {
        return rowNrDayHospitalByClinicTotal;
    }

    public static int getRowNrAmbulanceTotal() {
        return rowNrAmbulanceTotal;
    }

    public static int getRowNrStomatologyTotal() {
        return rowNrStomatologyTotal;
    }

    public static int getRowNrDiagnosticsTotal() {
        return rowNrDiagnosticsTotal;
    }

    public static int getRowNrDispensaryObservationTotal() {
        return rowNrDispensaryObservationTotal;
    }

    public static boolean getHmPerCapita(String xmlFileTitlePrefix) {
        return xmlFileTitlePrefix.equals(XmlPrefix.HM.getName()) && InvoiceData.getPerCapitaStandard();
    }

    public static boolean getCmPerCapita(String xmlFileTitlePrefix) {
        return xmlFileTitlePrefix.equals(XmlPrefix.CM.getName()) && InvoiceData.getPerCapitaStandard();
    }

    public static boolean getRmPerCapita(String xmlFileTitlePrefix) {
        return xmlFileTitlePrefix.equals(XmlPrefix.RM.getName()) && InvoiceData.getPerCapitaStandard();
    }

    public static boolean getCrPerCapita(String xmlFileTitlePrefix) {
        return xmlFileTitlePrefix.equals(XmlPrefix.CR.getName()) && InvoiceData.getPerCapitaStandard();
    }

    public static boolean getHmPerCapitaVisting(String xmlFileTitlePrefix, Department department) {
        return xmlFileTitlePrefix.equals(XmlPrefix.HM.toString()) && InvoiceData.getPerCapitaStandard() && department.equals(Department.CLINIC_VISITING);
    }

    public static void writeSummaryTablePerCapita(XSSFSheet sheet, AtomicInteger rowNr) {
        logger.info("public static void writeSummaryTablePerCapita(XSSFSheet sheet, AtomicInteger rowNr)");
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleRightBottomBordered(), Tag.SUM_POD.toString());
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleDoubleRightBottomBordered(), TableVerification.getSumPodXml());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleRightBottomBordered(), Department.CLINIC_VISITING.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleRightBottomBordered(), "");

        if (TableVerification.getSumPodDopXml() != 0) {
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), Tag.SUM_POD_DOP.toString());
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleDoubleRightBottomBordered(), TableVerification.getSumPodDopXml());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleRightBottomBordered(), "");
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleRightBottomBordered(), "");
        }

        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), Tag.SUM_FAP.toString());
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleDoubleRightBottomBordered(), TableVerification.getSumFapXml());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleDoubleRightBottomBordered(), Department.FAPS.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleRightBottomBordered(), "");

        mergeCells(sheet, rowNr);
        ExcelDesign.createCellString(sheet.getRow(rowNrUrgentTotal), 0, ExcelDesign.getStyleRightBottomBordered(), Tag.SUM_U.toString());
        ExcelDesign.createCellDouble(sheet.getRow(rowNrUrgentTotal), 1, ExcelDesign.getStyleDoubleRightBottomBordered(), TableVerification.getSumUxml());
        ExcelDesign.createCellString(sheet.getRow(rowNrUrgentTotal), 2, ExcelDesign.getStyleRightBottomBordered(), Department.CLINIC_URGENT.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNrConsultingTotal), 2, ExcelDesign.getStyleRightBottomBordered(), Department.CLINIC_CONSULTING.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNrHospitalTotal), 2, ExcelDesign.getStyleRightBottomBordered(), Department.HOSPITAL.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNrDayHospitalByHospitalTotal), 2, ExcelDesign.getStyleRightBottomBordered(), Department.DAY_HOSPITAL_BY_HOSPITAL.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNrDayHospitalByClinicTotal), 2, ExcelDesign.getStyleRightBottomBordered(), Department.DAY_HOSPITAL_BY_CLINIC.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNrAmbulanceTotal), 2, ExcelDesign.getStyleRightBottomBordered(), Department.AMBULANCE.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNrStomatologyTotal), 2, ExcelDesign.getStyleRightBottomBordered(), Department.STOMATOLOGY.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNrDiagnosticsTotal), 2, ExcelDesign.getStyleRightBottomBordered(), Department.DIAGNOSTICS.getName());
        ExcelDesign.createCellString(sheet.getRow(rowNrDispensaryObservationTotal), 2, ExcelDesign.getStyleRightBottomBordered(), Department.DISPENSARY_OBSERVATION.getName());
    }

    public static void mergeCells(XSSFSheet sheet, AtomicInteger rowNr) {
        logger.info("public static void mergeCells(XSSFSheet sheet, AtomicInteger rowNr)");
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), "");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottomBordered(), 0.00);
        rowNrUrgentTotal = rowNr.get();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), "");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottomBordered(), 0.00);
        rowNrConsultingTotal = rowNr.get();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), "");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottomBordered(), 0.00);
        rowNrHospitalTotal = rowNr.get();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), "");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottomBordered(), 0.00);
        rowNrDayHospitalByHospitalTotal = rowNr.get();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), "");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottomBordered(), 0.00);
        rowNrDayHospitalByClinicTotal = rowNr.get();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), "");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottomBordered(), 0.00);
        rowNrAmbulanceTotal = rowNr.get();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), "");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottomBordered(), 0.00);
        rowNrStomatologyTotal = rowNr.get();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), "");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottomBordered(), 0.00);
        rowNrDiagnosticsTotal = rowNr.get();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleRightBottomBordered(), "");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottomBordered(), 0.00);
        rowNrDispensaryObservationTotal = rowNr.get();
        sheet.addMergedRegion(new CellRangeAddress(rowNrUrgentTotal, rowNrDispensaryObservationTotal, 0, 0));
        sheet.addMergedRegion(new CellRangeAddress(rowNrUrgentTotal, rowNrDispensaryObservationTotal, 1, 1));
    }

    public static void setTotalDepartmentSums(XSSFSheet sheet, Department department, double departmentSumTotal) {
        logger.info("public static void setTotalDepartmentSums(XSSFSheet sheet, Department department, double departmentSumTotal)");
        if (department.equals(Department.CLINIC_URGENT)) {
            ExcelDesign.createCellDouble(sheet.getRow(getRowNrUrgentTotal()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), departmentSumTotal);
        } else if (department.equals(Department.CLINIC_CONSULTING)) {
            ExcelDesign.createCellDouble(sheet.getRow(getRowNrConsultingTotal()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), departmentSumTotal);
        } else if (department.equals(Department.HOSPITAL)) {
            ExcelDesign.createCellDouble(sheet.getRow(getRowNrHospitalTotal()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), departmentSumTotal);
        } else if (department.equals(Department.DAY_HOSPITAL_BY_HOSPITAL)) {
            ExcelDesign.createCellDouble(sheet.getRow(getRowNrDayHospitalByHospitalTotal()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), departmentSumTotal);
        } else if (department.equals(Department.DAY_HOSPITAL_BY_CLINIC)) {
            ExcelDesign.createCellDouble(sheet.getRow(getRowNrDayHospitalByClinicTotal()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), departmentSumTotal);
        } else if (department.equals(Department.AMBULANCE)) {
            ExcelDesign.createCellDouble(sheet.getRow(getRowNrAmbulanceTotal()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), departmentSumTotal);
        } else if (department.equals(Department.STOMATOLOGY)) {
            ExcelDesign.createCellDouble(sheet.getRow(getRowNrStomatologyTotal()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), departmentSumTotal);
        } else if (department.equals(Department.DIAGNOSTICS)) {
            ExcelDesign.createCellDouble(sheet.getRow(getRowNrDiagnosticsTotal()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), departmentSumTotal);
        } else if (department.equals(Department.DISPENSARY_OBSERVATION)) {
            ExcelDesign.createCellDouble(sheet.getRow(getRowNrDispensaryObservationTotal()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), departmentSumTotal);
        }
    }
}
