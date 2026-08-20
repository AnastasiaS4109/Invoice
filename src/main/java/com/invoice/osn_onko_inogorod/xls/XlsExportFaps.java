package com.invoice.osn_onko_inogorod.xls;

import com.invoice.main.*;
import com.invoice.main.design.ExcelDesign;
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
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

public class XlsExportFaps {
    private static final Logger logger = LogManager.getLogger(XlsExportFaps.class);
    static List<String> patientsPlanListPalkino = new LinkedList<>();
    static List<String> patientsPlanListPskov = new LinkedList<>();
    ;

    public static String writeData(XSSFSheet sheet, Department department, AtomicInteger rowNr,
                                   Map<String, Map<String, Map<String, List<Usl>>>> departmentMap, double sumFap) throws SQLException {
        logger.info("public static String writeData(XSSFSheet sheet, Department department, AtomicInteger rowNr,\nMap<String, Map<String, Map<String, List<Usl>>>> departmentMap, double sumFap)");
        String message = "";
        boolean hmPerCapita = PerCapita.getHmPerCapita(InvoiceData.getXmlFileTitlePrefix());
        double sum = 0.0;
        if (departmentMap != null) {
            String otdCode = departmentMap.values().stream().findFirst().get().values().stream().findFirst().get().values().stream().findFirst().get().get(0).getOtd();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getDepartmentHeading() + otdCode + " "
                    + Operations.getOtdNameMapT002().get(otdCode));
            int sumRow = rowNr.addAndGet(1);
            ExcelDesign.createCellString(sheet.createRow(sumRow), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getSummRURTotal());
            AtomicReference<Double> sumDepartment = new AtomicReference<>(0.0);
            writeSummaryTable(sheet, rowNr, "ФАПы ИТОГО", departmentMap);
            message = writeDepartmentTables(sheet, sumDepartment, rowNr, departmentMap);

            for (int i = 0; i < patientsPlanListPskov.size(); i++) {
                String idPac = patientsPlanListPskov.get(i);
                int a = 0;
                for (int j = 0; j < patientsPlanListPalkino.size(); j++) {
                    String id_Pac = patientsPlanListPalkino.get(j);
                    if (idPac.equals(id_Pac))
                        a++;
                }
            }
            sum = hmPerCapita ? sumFap : sumDepartment.get();
            ExcelDesign.createCellDouble(sheet.getRow(sumRow), 1, ExcelDesign.getStyleDoubleBoldRightBottom(), sum);
            TableVerification.setVerificationSumsXls(department, sum);
        }
        if (hmPerCapita) {
            PerCapita.setTotalDepartmentSums(sheet, department, sum);
        }

        return message;
    }

    public static String writeDepartmentTables(XSSFSheet sheet, AtomicReference<Double> sumDepartment, AtomicInteger rowNr,
                                               Map<String, Map<String, Map<String, List<Usl>>>> departmentMap) {
        logger.info("public static String writeDepartmentTables(XSSFSheet sheet, AtomicReference<Double> sumDepartment, AtomicInteger rowNr,\nMap<String, Map<String, Map<String, List<Usl>>>> departmentMap)");
        StringBuilder message = new StringBuilder("");
        for (Map.Entry<String, Map<String, Map<String, List<Usl>>>> structuralUnitEntry : departmentMap.entrySet()) {
            writeSummaryTable(sheet, rowNr, "ИТОГО " + structuralUnitEntry.getKey(), Map.ofEntries(structuralUnitEntry));
            Map<String, Map<String, List<Usl>>> strUnitMap = structuralUnitEntry.getValue();
            AtomicReference<Double> sumStrUnit = new AtomicReference<>(0.0);
            message.append(writeStructuralUnitTables(sheet, sumStrUnit, strUnitMap, rowNr));
            sumDepartment.updateAndGet(v -> v + sumStrUnit.get());
        }
        return message.toString();
    }

    public static String writeStructuralUnitTables(XSSFSheet sheet, AtomicReference<Double> sumStrUnit, Map<String, Map<String, List<Usl>>> structuralUnitMap,
                                                   AtomicInteger rowNr) {
        logger.info("public static String writeStructuralUnitTables(XSSFSheet sheet, AtomicReference<Double> sumStrUnit, Map<String, Map<String, List<Usl>>> structuralUnitMap,\nAtomicInteger rowNr)");
        StringBuilder message = new StringBuilder("");
        for (Map.Entry<String, Map<String, List<Usl>>> fapEntry : structuralUnitMap.entrySet()) {
            String fap = fapEntry.getKey();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(3)), 0, ExcelDesign.getStyleBoldLeftBottom(), fap);

            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 1, ExcelDesign.getStyleCenterBottom(), "Плановая");
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleCenterBottom(), "Неотл.");
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleLeftBottom(), "Экстр.");
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getPatientsQuantityHeading());

            List<Usl> fapUslList = fapEntry.getValue().values().stream().flatMap(Collection::stream).collect(Collectors.toList());
            LinkedList<String> idPacFapPlan = new LinkedList<>(fapUslList.stream().filter(u -> u.getForPom().equals("3")).map(Usl::getIdPac).distinct().collect(Collectors.toList()));
            LinkedList<String> idPacFapUrg = new LinkedList<>(fapUslList.stream().filter(u -> u.getForPom().equals("2")).map(Usl::getIdPac).distinct().collect(Collectors.toList()));
            LinkedList<String> idPacFapExt = new LinkedList<>(fapUslList.stream().filter(u -> u.getForPom().equals("1")).map(Usl::getIdPac).distinct().collect(Collectors.toList()));
            LinkedList<String> idPacFapPlan1 = new LinkedList<>(fapUslList.stream().filter(u -> u.getForPom().equals("3")).map(Usl::getIdPac).collect(Collectors.toList()));

            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntLeftBottom(), idPacFapPlan.size(), 1);
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntLeftBottom(), idPacFapUrg.size(), 2);
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntLeftBottom(), idPacFapExt.size(), 3);

            AtomicReference<Double> sumFap = new AtomicReference<>(0.0);
            message.append(writeFapTable(fapEntry.getValue(), sheet, rowNr, sumFap));

            sumStrUnit.updateAndGet(v -> v + sumFap.get());
        }
        return message.toString();
    }

    public static String writeFapTable(Map<String, List<Usl>> fapMap, XSSFSheet sheet, AtomicInteger rowNr, AtomicReference<Double> sumFap) {
        logger.info("public static String writeFapTable(Map<String, List<Usl>> fapMap, XSSFSheet sheet, AtomicInteger rowNr, AtomicReference<Double> sumFap)");
        String message = "";
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleCenterBottomBordered(), Xls.getUslCodeHeading());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleCenterBottomBordered(), Xls.getUslNameHeading());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleCenterBottomBordered(), Xls.getCasesQuantityHeading());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleCenterBottomBordered(), Xls.getUslQuantityHeading());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 4, ExcelDesign.getStyleCenterBottomBordered(), Xls.getTarifHeading());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 5, ExcelDesign.getStyleCenterBottomBordered(), Xls.getSummRUR());
        int casesQuantityFap = (int) fapMap.values().stream().flatMap(Collection::stream).map(Usl::getSlId).distinct().count();
        int uslQuantityFap = (int) fapMap.values().stream().flatMap(Collection::stream).map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY()).distinct().count();
        message = writeFap(fapMap, sheet, rowNr, sumFap);
        XSSFRow rowTotal = sheet.createRow(rowNr.addAndGet(1));
        ExcelDesign.createCellString(rowTotal, 0, ExcelDesign.getStyleLeftBottom(), Xls.getTotalInFapHeading());
        ExcelDesign.createCellDouble(rowTotal, 2, ExcelDesign.getStyleIntRightBottom(), casesQuantityFap);
        ExcelDesign.createCellDouble(rowTotal, 3, ExcelDesign.getStyleIntRightBottom(), uslQuantityFap);
        ExcelDesign.createCellDouble(rowTotal, 5, ExcelDesign.getStyleDoubleRightBottom(), sumFap.get());
        return message;
    }

    public static String writeFap(Map<String, List<Usl>> fapMap, XSSFSheet sheet, AtomicInteger rowNr, AtomicReference<Double> sumFap) {
        logger.info("public static String writeFap(Map<String, List<Usl>> fapMap, XSSFSheet sheet, AtomicInteger rowNr, AtomicReference<Double> sumFap)");
        StringBuilder message = new StringBuilder("");
        fapMap.values().stream().sorted(Comparator.comparing(list -> ((UslVisUrgConsStomFapsDiagnDisp) list.get(0)).getnmy())).forEach(listUsl -> {
            int uslQuantity = listUsl.size();
            int casesQuantity = (int) listUsl.stream().mapToInt(Usl::getSlId).distinct().count();
            double sumUsl = listUsl.stream().mapToDouble(Usl::getSum).sum();
            String nmy = ((UslVisUrgConsStomFapsDiagnDisp) listUsl.get(0)).getnmy();
            Optional<Double> tarif = listUsl.stream().map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getTarif()).filter(t -> t != 0.0).findFirst();
            List<Usl> uslList = listUsl.stream().sorted(Comparator.comparing(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getnmy())).collect(Collectors.toList());
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottomBordered(), ((UslVisUrgConsStomFapsDiagnDisp) uslList.get(0)).getnmy());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleLeftBottomBordered(), ((UslVisUrgConsStomFapsDiagnDisp) uslList.get(0)).getNameUsl());
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottomBordered(), casesQuantity, 2);
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottomBordered(), uslQuantity, 3);
            Optional<Double> optional = uslList.stream().map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getTarif()).filter(t -> t != 0.0).findFirst();
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 4, ExcelDesign.getStyleDoubleRightBottomBordered(), optional.orElse(0.0));
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 5, ExcelDesign.getStyleDoubleRightBottomBordered(), sumUsl);
            sumFap.updateAndGet(v -> v + sumUsl);
            message.append(TableVerification.verifyUslSum(Department.FAPS, nmy, tarif, uslQuantity, 0, sumUsl));
        });
        return message.toString();
    }

    public static void writeSummaryTable(XSSFSheet sheet, AtomicInteger rowNr, String structuralUnit, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap) {
        logger.info("public static void writeSummaryTable(XSSFSheet sheet, AtomicInteger rowNr, String structuralUnit, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap)");
        writeColumns(sheet, rowNr.addAndGet(2), structuralUnit);
        int patientsPlan = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().filter(usl -> usl.getForPom().equals("3")).map(Usl::getIdPac)))).distinct().count();
        int patientsUrg = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().filter(usl -> usl.getForPom().equals("2")).map(Usl::getIdPac)))).distinct().count();
        int patientsExtr = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().filter(usl -> usl.getForPom().equals("1")).map(Usl::getIdPac)))).distinct().count();
        int patientsTotal = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().map(Usl::getIdPac)))).distinct().count();

        int casesPlan = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().filter(usl -> usl.getForPom().equals("3")).map(Usl::getIdCase)))).distinct().count();
        int casesUrg = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().filter(usl -> usl.getForPom().equals("2")).map(Usl::getIdCase)))).distinct().count();
        int casesExtr = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().filter(usl -> usl.getForPom().equals("1")).map(Usl::getIdCase)))).distinct().count();
        int casesTotal = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().map(Usl::getIdCase)))).distinct().count();

        int servicesPlan = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().filter(usl -> usl.getForPom().equals("3")).
                        map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY())))).distinct().count();
        int servicesUrg = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().filter(usl -> usl.getForPom().equals("2")).
                        map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY())))).distinct().count();
        int servicesExtr = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().filter(usl -> usl.getForPom().equals("1")).
                        map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY())))).distinct().count();
        int servicesTotal = (int) departmentMap.values().stream().flatMap(map -> map.values().stream().flatMap(m -> m.values().stream().
                flatMap(list -> list.stream().map(u -> ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY())))).distinct().count();

        writeLineInt(sheet, rowNr.addAndGet(1), Xls.getPatientsQuantityTotalHeading(), patientsPlan, patientsUrg, patientsExtr, patientsTotal);
        writeLineInt(sheet, rowNr.addAndGet(1), Xls.getCasesQuantityTotalHeading(), casesPlan, casesUrg, casesExtr, casesTotal);
        writeLineInt(sheet, rowNr.addAndGet(1), Xls.getUslQuantityTotalHeading(), servicesPlan, servicesUrg, servicesExtr, servicesTotal);

    }

    public static void writeColumns(XSSFSheet sheet, int rowNr, String structuralUnit) {
        ExcelDesign.createCellString(sheet.createRow(rowNr), 0, ExcelDesign.getStyleBoldLeftBottomBordered(), structuralUnit);
        ExcelDesign.createCellString(sheet.getRow(rowNr), 1, ExcelDesign.getStyleBoldLeftBottomBordered(), Xls.getPlanAidHeading());
        ExcelDesign.createCellString(sheet.getRow(rowNr), 2, ExcelDesign.getStyleBoldLeftBottomBordered(), Xls.getUrgentAidHeading());
        ExcelDesign.createCellString(sheet.getRow(rowNr), 3, ExcelDesign.getStyleBoldLeftBottomBordered(), Xls.getEmergencyAidHeading());
        ExcelDesign.createCellString(sheet.getRow(rowNr), 4, ExcelDesign.getStyleBoldLeftBottomBordered(), Xls.getTotal());
    }

    public static void writeLineInt(XSSFSheet sheet, int rowNr, String lineName, int plan, int urg, int emerg, int total) {
        ExcelDesign.createCellString(sheet.createRow(rowNr), 0, ExcelDesign.getStyleLeftBottomBordered(), lineName);
        ExcelDesign.createCellInteger(sheet.getRow(rowNr), ExcelDesign.getStyleIntBoldLeftBottomBordered(), plan, 1);
        ExcelDesign.createCellInteger(sheet.getRow(rowNr), ExcelDesign.getStyleIntBoldLeftBottomBordered(), urg, 2);
        ExcelDesign.createCellInteger(sheet.getRow(rowNr), ExcelDesign.getStyleIntBoldLeftBottomBordered(), emerg, 3);
        ExcelDesign.createCellInteger(sheet.getRow(rowNr), ExcelDesign.getStyleIntBoldLeftBottomBordered(), total, 4);
    }
}
