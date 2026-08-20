package com.invoice.osn_onko_inogorod.xls;

import com.invoice.main.design.ExcelDesign;
import com.invoice.main.InvoiceData;
import com.invoice.main.message.Xls;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.osn_onko_inogorod.enumeration.StructuralUnit;
import com.invoice.osn_onko_inogorod.usl.Usl;
import com.invoice.osn_onko_inogorod.usl.UslVisUrgConsStomFapsDiagnDisp;
import com.invoice.osn_onko_inogorod.verification.TableVerification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class XlsExportStomatology {
    private static final Logger logger = LogManager.getLogger(XlsExportStomatology.class);
    private static double sum = 0.0;

    public static void writeData(XSSFSheet sheet, Department department, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap) {
        logger.info("public static void writeData(XSSFSheet sheet, Department department, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap)");
        boolean hmPerCapita = PerCapita.getHmPerCapita(InvoiceData.getXmlFileTitlePrefix());
        if (departmentMap != null) {
            List<Usl> uslTotalList = departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                    flatMap(Collection::stream))).collect(Collectors.toList());
            List<Usl> uslUrgList = departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                    flatMap(Collection::stream))).filter(u -> u.getForPom().equals("2")).collect(Collectors.toList());
            List<Usl> uslPlanList = departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                    flatMap(Collection::stream))).filter(u -> u.getForPom().equals("3")).collect(Collectors.toList());
            writeSummaryTable(sheet, StructuralUnit.FILIAL.getName() + StructuralUnit.STOMATOLOGY.getName(), rowNr, uslPlanList, uslUrgList, uslTotalList);
            writeDepartmentTables(sheet, rowNr, departmentMap);
            TableVerification.setVerificationSumsXls(department, sum);
        }
        if (hmPerCapita)
            PerCapita.setTotalDepartmentSums(sheet, department, sum);
    }

    public static void writeSummaryTable(XSSFSheet sheet, String structuralUnit, AtomicInteger rowNr, List<Usl> uslPlanList, List<Usl> uslUrgList, List<Usl> uslTotalList) {
        logger.info("public static void writeSummaryTable(XSSFSheet sheet, String structuralUnit, AtomicInteger rowNr, List<Usl> uslPlanList, List<Usl> uslUrgList, List<Usl> uslTotalList)");
        writeColumns(sheet, rowNr, structuralUnit);
        int patientsPlanDepartment = (int) uslPlanList.stream().map(Usl::getIdPac).distinct().count();
        int patientsUrgDepartment = (int) uslUrgList.stream().map(Usl::getIdPac).distinct().count();
        int patientsDepartment = (int) uslTotalList.stream().map(Usl::getIdPac).distinct().count();
        int casesPlanDepartment = (int) uslPlanList.stream().map(Usl::getIdCase).distinct().count();
        int casesUrgDepartment = (int) uslUrgList.stream().map(Usl::getIdCase).distinct().count();
        int casesDepartment = (int) uslTotalList.stream().map(Usl::getIdCase).distinct().count();
        int uslPlanDepartment = (int) uslPlanList.stream().map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY()).distinct().count();
        int uslUrgDepartment = (int) uslUrgList.stream().map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY()).distinct().count();
        int uslDepartment = (int) uslTotalList.stream().map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY()).distinct().count();
        double uetPlanDepartment = uslPlanList.stream().mapToDouble(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getUetPerUnit() * ((UslVisUrgConsStomFapsDiagnDisp) u).getKolUsl()).sum();
        double uetUrgDepartment = uslUrgList.stream().mapToDouble(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getUetPerUnit() * ((UslVisUrgConsStomFapsDiagnDisp) u).getKolUsl()).sum();
        double uetDepartment = uslTotalList.stream().mapToDouble(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getUetPerUnit() * ((UslVisUrgConsStomFapsDiagnDisp) u).getKolUsl()).sum();
        double sumPlanDepartment = uslPlanList.stream().mapToDouble(Usl::getSum).sum();
        double sumUrgDepartment = uslUrgList.stream().mapToDouble(Usl::getSum).sum();
        double sumDepartment = uslTotalList.stream().mapToDouble(Usl::getSum).sum();
        if (structuralUnit.equals(StructuralUnit.FILIAL.getName() + StructuralUnit.STOMATOLOGY.getName()))
            sum = sumDepartment;
        writeLineInt(sheet, rowNr.addAndGet(1), Xls.getPatientsQuantityHeading(), patientsPlanDepartment, patientsUrgDepartment, patientsDepartment);
        writeLineInt(sheet, rowNr.addAndGet(1), Xls.getCasesQuantityHeading() + ":", casesPlanDepartment, casesUrgDepartment, casesDepartment);
        writeLineInt(sheet, rowNr.addAndGet(1), Xls.getUslQuantityHeading() + ":", uslPlanDepartment, uslUrgDepartment, uslDepartment);
        writeLineDouble(sheet, rowNr.addAndGet(1), Xls.getUetHeading() + ":", uetPlanDepartment, uetUrgDepartment, uetDepartment);
        writeLineDouble(sheet, rowNr.addAndGet(1), Xls.getSummRUR() + ":", sumPlanDepartment, sumUrgDepartment, sumDepartment);
    }

    public static void writeDepartmentTables(XSSFSheet sheet, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap) {
        logger.info("public static void writeDepartmentTables(XSSFSheet sheet, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap)");
        for (Map.Entry<String, Map<String, Map<String, List<Usl>>>> structuralUnitEntry : departmentMap.entrySet()) {
            Map<String, Map<String, List<Usl>>> structuralUnitMap = structuralUnitEntry.getValue();
            List<Usl> uslTotalList = structuralUnitMap.values().stream().flatMap(map -> map.values().stream().flatMap(Collection::stream)).collect(Collectors.toList());
            List<Usl> uslUrgList = structuralUnitMap.values().stream().flatMap(map -> map.values().stream().flatMap(Collection::stream)).filter(u -> u.getForPom().equals("2")).collect(Collectors.toList());
            List<Usl> uslPlanList = structuralUnitMap.values().stream().flatMap(map -> map.values().stream().flatMap(Collection::stream)).filter(u -> u.getForPom().equals("3")).collect(Collectors.toList());
            writeSummaryTable(sheet, structuralUnitEntry.getKey(), rowNr, uslPlanList, uslUrgList, uslTotalList);
        }
    }

    public static void writeColumns(XSSFSheet sheet, AtomicInteger rowNr, String structuralUnit) {
        int filialLine = rowNr.addAndGet(2);
        ExcelDesign.createCellString(sheet.createRow(filialLine), 0, ExcelDesign.getStyleBoldLeftBottom(), structuralUnit);
        ExcelDesign.createCellString(sheet.getRow(filialLine), 1, ExcelDesign.getStyleBoldLeftBottom(), Xls.getPlanAidHeading());
        ExcelDesign.createCellString(sheet.getRow(filialLine), 2, ExcelDesign.getStyleBoldLeftBottom(), Xls.getUrgentAidHeading());
        ExcelDesign.createCellString(sheet.getRow(filialLine), 3, ExcelDesign.getStyleBoldLeftBottom(), Xls.getTotal());
    }


    public static void writeLineInt(XSSFSheet sheet, int line, String lineName, int plan, int urg, int total) {
        ExcelDesign.createCellString(sheet.createRow(line), 0, ExcelDesign.getStyleLeftBottom(), lineName);
        ExcelDesign.createCellInteger(sheet.getRow(line), ExcelDesign.getStyleIntLeftBottom(), plan, 1);
        ExcelDesign.createCellInteger(sheet.getRow(line), ExcelDesign.getStyleIntLeftBottom(), urg, 2);
        ExcelDesign.createCellInteger(sheet.getRow(line), ExcelDesign.getStyleIntBoldLeftBottom(), total, 3);
    }

    public static void writeLineDouble(XSSFSheet sheet, int line, String lineName, double plan, double urg, double total) {
        ExcelDesign.createCellString(sheet.createRow(line), 0, ExcelDesign.getStyleLeftBottom(), lineName);
        ExcelDesign.createCellDouble(sheet.getRow(line), 1, ExcelDesign.getStyleDoubleBoldLeftBottom(), plan);
        ExcelDesign.createCellDouble(sheet.getRow(line), 2, ExcelDesign.getStyleDoubleLeftBottom(), urg);
        ExcelDesign.createCellDouble(sheet.getRow(line), 3, ExcelDesign.getStyleDoubleBoldLeftBottom(), total);
    }
}
