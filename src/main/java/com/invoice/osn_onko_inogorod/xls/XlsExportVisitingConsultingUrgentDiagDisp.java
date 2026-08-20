package com.invoice.osn_onko_inogorod.xls;

import com.invoice.main.design.ExcelDesign;
import com.invoice.main.InvoiceData;
import com.invoice.main.Operations;
import com.invoice.main.message.Xls;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.osn_onko_inogorod.usl.Usl;
import com.invoice.osn_onko_inogorod.usl.UslVisUrgConsStomFapsDiagnDisp;
import com.invoice.osn_onko_inogorod.verification.TableVerification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class XlsExportVisitingConsultingUrgentDiagDisp {
    private static final Logger logger = LogManager.getLogger(XlsExportVisitingConsultingUrgentDiagDisp.class);

    public static String writeData(XSSFSheet sheet, Department department, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap,
                                   double sumPod) throws SQLException {
        logger.info("public static String writeData(XSSFSheet sheet, Department department, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap,\ndouble sumPod)");
        String message = "";
        boolean hmPerCapita = PerCapita.getHmPerCapita(InvoiceData.getXmlFileTitlePrefix());
        boolean hmPerCapitaVisiting = hmPerCapita && department.equals(Department.CLINIC_VISITING);
        double sumDepartment = 0.0;
        if (departmentMap != null) {
            List<Usl> uslList = departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().flatMap(List::stream))).collect(Collectors.toList());
            int patientsQuantityDepartment = (int) uslList.stream().map(Usl::getIdPac).distinct().count();
            int casesQuantityDepartment = (int) uslList.stream().map(Usl::getSlId).distinct().count();
            int uslQuantityDepartment = (int) uslList.stream().map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY()).distinct().count();
            sumDepartment = (hmPerCapitaVisiting) ? sumPod : (uslList.isEmpty()) ? 0.00 : uslList.stream().mapToDouble(Usl::getSum).sum();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getPatientsQuantityHeading());
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), patientsQuantityDepartment, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getCasesQuantityHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), casesQuantityDepartment, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getUslQuantityHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), uslQuantityDepartment, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getSummRUR() + ":");
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleDoubleBoldRightBottom(), sumDepartment);
            TableVerification.setVerificationSumsXls(department, sumDepartment);
            message = writeDepartmentTables(department, departmentMap, sheet, rowNr);
        }
        if (hmPerCapita)
            PerCapita.setTotalDepartmentSums(sheet, department, sumDepartment);

        return message;
    }


    public static String writeDepartmentTables(Department department, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap, XSSFSheet sheet, AtomicInteger rowNr) throws SQLException {
        logger.info("public static String writeDepartmentTables(Department department, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap, XSSFSheet sheet, AtomicInteger rowNr)");
        StringBuilder message = new StringBuilder("");
        for (Map.Entry<String, Map<String, Map<String, List<Usl>>>> structuralUnitEntry : departmentMap.entrySet()) {
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), structuralUnitEntry.getKey());
            int patientsQuantityStructUnit = (int) structuralUnitEntry.getValue().values().stream().flatMap(m -> m.values().stream().flatMap(Collection::stream)).map(Usl::getIdPac).distinct().count();
            int casesQuantityStructUnit = (int) structuralUnitEntry.getValue().values().stream().flatMap(map -> map.values().stream().flatMap(List::stream)).collect(Collectors.toList()).
                    stream().map(Usl::getSlId).distinct().count();
            int uslQuantityStructUnit = (int) structuralUnitEntry.getValue().values().stream().flatMap(map -> map.values().stream().flatMap(List::stream)).collect(Collectors.toList()).
                    stream().map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY()).distinct().count();
            double sumStructUnit = structuralUnitEntry.getValue().values().stream().flatMap(map -> map.values().stream().flatMap(List::stream)).collect(Collectors.toList()).
                    stream().mapToDouble(Usl::getSum).sum();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getPatientsQuantityHeading());
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), patientsQuantityStructUnit, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getCasesQuantityHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), casesQuantityStructUnit, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getUslQuantityHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), uslQuantityStructUnit, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getSummRUR() + ":");
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleDoubleRightBottom(), sumStructUnit);
            message.append(writeStructuralUnitTables(department, structuralUnitEntry.getValue(), sheet, rowNr));
        }
        return message.toString();
    }

    public static String writeStructuralUnitTables(Department department, Map<String, Map<String, List<Usl>>> structuralUnitMap, XSSFSheet sheet, AtomicInteger rowNr) throws SQLException {
        logger.info("public static String writeStructuralUnitTables(Department department, Map<String, Map<String, List<Usl>>> structuralUnitMap, XSSFSheet sheet, AtomicInteger rowNr)");
        StringBuilder message = new StringBuilder("");
        List<Map.Entry<String, Map<String, List<Usl>>>> listOfEntriesOtd = new LinkedList<>(structuralUnitMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).
                collect(Collectors.toCollection(LinkedHashSet::new)));
        for (int i = 0; i < listOfEntriesOtd.size(); i++) {
            Map.Entry<String, Map<String, List<Usl>>> otdEntry = listOfEntriesOtd.get(i);
            List<Usl> uslOtdList = otdEntry.getValue().values().stream().flatMap(Collection::stream).collect(Collectors.toList());
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet((department.equals(Department.CLINIC_VISITING) || department.equals(Department.DIAGNOSTICS) ||
                            department.equals(Department.DISPENSARY_OBSERVATION)) ? 3 : 2)),
                    0, ExcelDesign.getStyleLeftBottom(), Xls.getDepartmentHeading() + otdEntry.getKey() + " "
                            + Operations.getOtdNameMapT002().get(otdEntry.getKey()));
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleCenterBottomBordered(), Xls.getUslCodeHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleCenterBottomBordered(), Xls.getUslNameHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleCenterBottomBordered(), Xls.getCasesQuantityHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleCenterBottomBordered(), Xls.getUslQuantityHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 4, ExcelDesign.getStyleCenterBottomBordered(), Xls.getTarifHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 5, ExcelDesign.getStyleCenterBottomBordered(), Xls.getSummRUR());
            message.append(writeOtdTables(department, otdEntry.getValue(), sheet, rowNr));
            XSSFRow rowTotal = sheet.createRow(rowNr.addAndGet(1));
            ExcelDesign.createCellString(rowTotal, 0, ExcelDesign.getStyleLeftBottom(), Xls.getTotalInDepartmentHeading());
            ExcelDesign.createCellDouble(rowTotal, 2, ExcelDesign.getStyleIntRightBottom(), uslOtdList.stream().map(Usl::getSlId).distinct().count());
            ExcelDesign.createCellDouble(rowTotal, 3, ExcelDesign.getStyleIntRightBottom(), uslOtdList.size());
            ExcelDesign.createCellDouble(rowTotal, 5, ExcelDesign.getStyleDoubleRightBottom(), uslOtdList.stream().mapToDouble(Usl::getSum).sum());
        }
        return message.toString();
    }

    public static String writeOtdTables(Department department, Map<String, List<Usl>> otdMap, XSSFSheet sheet, AtomicInteger rowNr) {
        logger.info("public static String writeOtdTables(Department department, Map<String, List<Usl>> otdMap, XSSFSheet sheet, AtomicInteger rowNr)");
        StringBuilder message = new StringBuilder("");
        otdMap.values().stream().sorted(Comparator.comparing(list -> ((UslVisUrgConsStomFapsDiagnDisp) list.get(0)).getnmy())).forEach(listUsl -> {
            int uslQuantity = listUsl.size();
            int slQuantity = (int) listUsl.stream().map(Usl::getSlId).distinct().count();
            double sumUsl = listUsl.stream().mapToDouble(Usl::getSum).sum();
            String nmy = ((UslVisUrgConsStomFapsDiagnDisp) listUsl.get(0)).getnmy();
            String nameUsl = ((UslVisUrgConsStomFapsDiagnDisp) listUsl.get(0)).getNameUsl();
            int sumVnullCount = (int) listUsl.stream().filter(u -> u.getSum() == 0.00).count();
            Optional<Double> tarif = listUsl.stream().map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getTarif()).filter(t -> t != 0.0).findFirst();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottomBordered(), nmy);
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleLeftBottomBordered(), XlsExport.getNameUsl(department, nmy, nameUsl));
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottomBordered(), slQuantity, 2);
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottomBordered(), uslQuantity, 3);
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 4, ExcelDesign.getStyleDoubleRightBottomBordered(), tarif.orElse(0.0));
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 5, ExcelDesign.getStyleDoubleRightBottomBordered(), sumUsl);
            message.append(TableVerification.verifyUslSum(department, nmy, tarif, uslQuantity, sumVnullCount, sumUsl));
        });
        return message.toString();
    }
}
