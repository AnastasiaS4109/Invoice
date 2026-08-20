package com.invoice.osn_onko_inogorod.xls;

import com.invoice.main.design.ExcelDesign;
import com.invoice.main.InvoiceData;
import com.invoice.main.Operations;
import com.invoice.main.message.Xls;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.osn_onko_inogorod.usl.Usl;
import com.invoice.osn_onko_inogorod.usl.UslSt;
import com.invoice.osn_onko_inogorod.verification.TableVerification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class XlsExportHospital {
    private static final Logger logger = LogManager.getLogger(XlsExportHospital.class);

    public static void writeData(String codeMo, XSSFSheet sheet, Department department, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap) throws SQLException {
        logger.info("public static void writeData(String codeMo, XSSFSheet sheet, Department department, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap)");
        boolean hmPerCapita = PerCapita.getHmPerCapita(InvoiceData.getXmlFileTitlePrefix());
        double sumDepartment = 0.0;
        if (departmentMap != null) {
            List<Usl> uslList = departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().flatMap(List::stream))).collect(Collectors.toList());
            int patientsQuantityDepartment = (int) uslList.stream().map(Usl::getIdPac).distinct().count();
            int casesQuantityDepartment = (int) uslList.stream().map(Usl::getSlId).distinct().count();
            int koikoDaysDepartment = (int) uslList.stream().mapToDouble(u -> ((UslSt) u).getKd()).sum();
            sumDepartment = uslList.stream().mapToDouble(Usl::getSum).sum();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getPatientsQuantityHeading());
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), patientsQuantityDepartment, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getCasesQuantityHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), casesQuantityDepartment, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getKoikoDaysHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), koikoDaysDepartment, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getSummRUR() + ":");
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleDoubleBoldRightBottom(), sumDepartment);
            writeDepartmentTables(codeMo, departmentMap, sheet, rowNr);
            TableVerification.setVerificationSumsXls(department, sumDepartment);
        }
        if (hmPerCapita) {
            PerCapita.setTotalDepartmentSums(sheet, department, sumDepartment);
        }
    }

    public static void writeDepartmentTables(String codeMo, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap, XSSFSheet sheet, AtomicInteger rowNr) throws SQLException {
        logger.info("public static void writeDepartmentTables(String codeMo, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap, XSSFSheet sheet, AtomicInteger rowNr)");
        for (Map.Entry<String, Map<String, Map<String, List<Usl>>>> structuralUnitEntry : departmentMap.entrySet()) {
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), structuralUnitEntry.getKey());
            List<Usl> uslStList = structuralUnitEntry.getValue().values().stream().flatMap(map -> map.values().stream().flatMap(Collection::stream)).collect(Collectors.toList());
            int patientsQuantityStructUnit = (int) uslStList.stream().map(Usl::getIdPac).distinct().count();
            int casesQuantityStructUnit = (int) uslStList.stream().map(Usl::getSlId).distinct().count();
            int kdQuantityStructUnit = (int) uslStList.stream().mapToDouble(usl -> ((UslSt) usl).getKd()).sum();
            double sumStructUnit = uslStList.stream().mapToDouble(Usl::getSum).sum();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getPatientsQuantityHeading());
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), patientsQuantityStructUnit, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getCasesQuantityHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), casesQuantityStructUnit, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getKoikoDaysHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), kdQuantityStructUnit, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getSummRUR() + ":");
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleDoubleRightBottom(), sumStructUnit);
            writeStructuralUnitTables(codeMo, structuralUnitEntry.getValue(), sheet, rowNr);
        }
    }

    public static void writeStructuralUnitTables(String codeMo, Map<String, Map<String, List<Usl>>> structuralUnitMap, XSSFSheet sheet, AtomicInteger rowNr) throws SQLException {
        logger.info("public static void writeStructuralUnitTables(String codeMo, Map<String, Map<String, List<Usl>>> structuralUnitMap, XSSFSheet sheet, AtomicInteger rowNr)");
        boolean codeMo600039 = codeMo.equals("600039");
        for (Map.Entry<String, Map<String, List<Usl>>> otdEntry : structuralUnitMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors.toCollection(LinkedHashSet::new))) {
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getDepartmentHeading() + otdEntry.getKey() + " " + Operations.getOtdNameMapT002().get(otdEntry.getKey()));
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleCenterBottomBordered(), "Код КСГ");
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), codeMo600039 ? 1 : 0, ExcelDesign.getStyleCenterBottomBordered(), "Диагноз");
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), codeMo600039 ? 2 : 1, ExcelDesign.getStyleCenterBottomBordered(), Xls.getCasesQuantityHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), codeMo600039 ? 3 : 2, ExcelDesign.getStyleCenterBottomBordered(), "Кол-во к/д");
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), codeMo600039 ? 4 : 3, ExcelDesign.getStyleCenterBottomBordered(), Xls.getSummRUR());
            List<Usl> uslStList = otdEntry.getValue().values().stream().flatMap(Collection::stream).collect(Collectors.toList());
            writeOtdTables(codeMo600039, otdEntry.getValue(), sheet, rowNr);
            XSSFRow rowTotal = sheet.createRow(rowNr.addAndGet(1));
            ExcelDesign.createCellString(rowTotal, 0, ExcelDesign.getStyleLeftBottom(), Xls.getTotalInDepartmentHeading());
            ExcelDesign.createCellDouble(rowTotal, codeMo600039 ? 2 : 1, ExcelDesign.getStyleIntRightBottom(), uslStList.stream().map(Usl::getSlId).distinct().count());
            ExcelDesign.createCellDouble(rowTotal, codeMo600039 ? 3 : 2, ExcelDesign.getStyleIntRightBottom(), uslStList.stream().mapToDouble(u -> ((UslSt) u).getKd()).sum());
            ExcelDesign.createCellDouble(rowTotal, codeMo600039 ? 4 : 3, ExcelDesign.getStyleDoubleRightBottom(), uslStList.stream().mapToDouble(Usl::getSum).sum());
        }
    }

    public static void writeOtdTables(boolean codeMo600039, Map<String, List<Usl>> otdMap, XSSFSheet sheet, AtomicInteger rowNr) {
        logger.info("public static void writeOtdTables(boolean codeMo600039, Map<String, List<Usl>> otdMap, XSSFSheet sheet, AtomicInteger rowNr)");
        otdMap.values().stream().sorted(Comparator.comparing(list -> ((UslSt) list.get(0)).getNksg())).forEach(listUsl -> {
                    List<Usl> ksgKpgList = listUsl.stream().sorted(Comparator.comparing(u -> ((UslSt) u).getNksg())).collect(Collectors.toList());
                    Map<String, List<Usl>> diagUslMap;
                    if (codeMo600039) {
                        diagUslMap = ksgKpgList.stream().collect(Collectors.groupingBy(u -> ((UslSt) u).getDs1()));
                        String nKsg = ((UslSt) ksgKpgList.get(0)).getNksg();
                        for (Map.Entry<String, List<Usl>> diagUslEntry : diagUslMap.entrySet()) {
                            List<Usl> diagUslList = diagUslEntry.getValue();
                            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottomBordered(), nKsg);
                            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleLeftBottomBordered(), diagUslEntry.getKey());
                            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottomBordered(), diagUslList.size(), 2);
                            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottomBordered(), diagUslList.stream().mapToInt(u -> ((UslSt) u).getKd()).sum(), 3);
                            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), codeMo600039 ? 4 : 3, ExcelDesign.getStyleDoubleRightBottomBordered(), diagUslList.stream().mapToDouble(Usl::getSum).sum());
                        }
                    } else {
                        String nKsg = ((UslSt) listUsl.get(0)).getNksg();
                        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottomBordered(), nKsg);
                        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottomBordered(), listUsl.size(), 1);
                        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottomBordered(), ksgKpgList.stream().mapToInt(u -> ((UslSt) u).getKd()).sum(), 2);
                        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), ksgKpgList.stream().mapToDouble(Usl::getSum).sum());
                    }
                }
        );
    }
}
