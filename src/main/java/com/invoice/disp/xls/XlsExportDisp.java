package com.invoice.disp.xls;

import com.invoice.disp.DispButton;
import com.invoice.disp.map.DispMap;
import com.invoice.disp.usl.UslDisp;
import com.invoice.disp.verification.TableVerificationDisp;
import com.invoice.main.*;
import com.invoice.main.design.ExcelDesign;
import com.invoice.main.design.FxDesign;
import com.invoice.main.enumeration.MedicalOrganization;
import com.invoice.main.enumeration.Tag;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.main.message.Xls;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;
import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toMap;

public class XlsExportDisp {
    private static final Logger logger = LogManager.getLogger(XlsExportDisp.class);
    static String fileInvoiceName;
    static String fileDuplicatesName;
    static List<LinkedHashMap<String, String>> idCaseIdPacCompoundList = new LinkedList<>();
    static int duplicatesQuantity = 0;
    static final String CYTOLOGY_USL_CODE = "612042";
    static final String CYTOLOGY_USL_NAME = "Цитологическое исследование\n\r  мазка (соскоба) с  шейки матки\n\r на цитологическое исследование\n\r  при его окрашивании по Папаниколау.\n\r По  межучрежденческим расчетам.\n\r Исполнитель ГБУЗ «ПОКОД» (код МО)\n\r 600002 по договору от 01 июля 2023г.";
    static final int CYTOLOGY_TARIF = 400;
    static int cytologyUslQuantity = 0;

    public static StringBuilder createInvoiceAndDuplicateFiles(List<UslDisp> listUsl) throws IOException {
        logger.info("public static StringBuilder createInvoiceAndDuplicateFiles(List<UslDisp> listUsl)");
        XSSFWorkbook workbook = new XSSFWorkbook();
        ExcelDesign.defineStyles(workbook);
        String codeMo = InvoiceData.getCodeMo();
        StringBuilder message = new StringBuilder("");
        message.append(DispMap.buildMapFromUslList(listUsl));
        message.append(createInvoice(workbook, codeMo, InvoiceData.getNameMo(), InvoiceData.getInvoiceNr(), InvoiceData.getSumVxml(), InvoiceData.getLocalDate(), InvoiceData.getYear(), DispMap.getDispMap()));
        createDuplicatesFile();
        fileInvoiceName = Xls.getInvoice_() + InvoiceData.getXmlFileTitlePrefix() + "_" + codeMo + "_" + ExcelDesign.getDayMonthYearFormatter().format(InvoiceData.getLocalDate()) + Xls.getXls();
        FileOutputStream fileOut = new FileOutputStream(FxDesign.getOutputFolder() + fileInvoiceName);
        workbook.write(fileOut);
        return message;
    }

    static String createInvoice(XSSFWorkbook excelWorkbook, String codeMo, String nameMo, String schetNr, double sum,
                                LocalDate date, String year, Map<String, Map<String, Map<String, List<UslDisp>>>> mapUsl) {
        logger.info("static String createInvoice(XSSFWorkbook excelWorkbook, String codeMo, String nameMo, String schetNr, double sum,\nLocalDate date, String year, Map<String, Map<String, Map<String, List<UslDisp>>>> mapUsl)");
        XSSFSheet sheet = excelWorkbook.createSheet(Xls.getInvoice());
        ExcelDesign.defineStyles(excelWorkbook);
        XSSFRow row = sheet.createRow((short) 1);
        AtomicInteger rowNr = new AtomicInteger(row.getRowNum());
        InvoiceData.writeXlsFileHeader(sheet, row, rowNr, schetNr, nameMo, date, year, sum);
        String summ = Xls.getSummRUR();
        String medicalExaminationType = DispButton.getDispType().getName();
        String medicalExaminationTypeShort = medicalExaminationType.substring(0, medicalExaminationType.length() - 3);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottomUnderline(), medicalExaminationTypeShort);

        List<UslDisp> uslDispList = mapUsl.values().stream().flatMap(map -> map.values().stream().flatMap(mp -> map.values().stream().flatMap(m -> m.values().stream().flatMap(Collection::stream)))).collect(Collectors.toList());
        int patientsQuantity = (int) uslDispList.stream().map(UslDisp::getIdPac).distinct().count();
        int casesQuantityDepartment = (int) uslDispList.stream().map(UslDisp::getIdCase).distinct().count();
        int uslQuantityDepartment = (int) uslDispList.stream().map(UslDisp::getRTY).distinct().count();

        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleItalicBoldLeftBottom(), "Кол-во пациентов по реестру .xml ИТОГО:");
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntItalicBoldRightBottom(), patientsQuantity, 1);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleItalicBoldLeftBottom(), Xls.getDuplicatesQuantityHeading());
        int duplicatesRow = rowNr.get();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleItalicBoldLeftBottom(), Xls.getCasesQuantityTotalHeading());
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntItalicBoldRightBottom(), casesQuantityDepartment, 1);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleItalicBoldLeftBottom(), Xls.getUslQuantityTotalHeading());
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntItalicBoldRightBottom(), uslQuantityDepartment, 1);

        TableVerificationDisp.resetToZeroSumVxls();

        StringBuilder messageInvoice = writeTables(sheet, codeMo, rowNr, mapUsl, summ);
        ExcelDesign.createCellInteger(sheet.getRow(duplicatesRow), ExcelDesign.getStyleIntItalicBoldRightBottom(), getDuplicatesQuantity(), 1);

        messageInvoice.append(TableVerificationDisp.verifySumV());
        Xls.setMainDoctorHeading(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(3)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getMainDoctorHeading());
        Xls.setChiefAccountantHeading(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getChiefAccountantHeading());
        Xls.setLocusSigilli(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getLocusSigilli());
        return messageInvoice.toString();
    }

    public static StringBuilder writeTables(XSSFSheet sheet, String codeMo, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<UslDisp>>>> mapUsl, String summ) {
        logger.info("public static StringBuilder writeTables(XSSFSheet sheet, String codeMo, AtomicInteger rowNr, Map<String, Map<String, Map<String, List<UslDisp>>>> mapUsl, String summ)");
        StringBuilder message = new StringBuilder("");
        for (Map.Entry<String, Map<String, Map<String, List<UslDisp>>>> structuralUnitEntry : mapUsl.entrySet()) {
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), structuralUnitEntry.getKey());
            List<UslDisp> uslDispListStructUnit = structuralUnitEntry.getValue().values().stream().flatMap(map -> map.values().stream().flatMap(Collection::stream)).collect(Collectors.toList());
            int patientsQuantityStructUnit = (int) uslDispListStructUnit.stream().map(UslDisp::getIdPac).distinct().count();
            int casesQuantityStructUnit = (int) uslDispListStructUnit.stream().map(UslDisp::getSlId).distinct().count();
            int uslQuantityStructUnit = (int) uslDispListStructUnit.stream().map(UslDisp::getRTY).distinct().count();
            double sumStructUnit = uslDispListStructUnit.stream().map(u->Double.valueOf(u.getSumVusl())).mapToDouble(s -> s).sum();
            LinkedHashMap<String, String> idPacMap = new LinkedHashMap<>(structuralUnitEntry.getValue().values().stream().flatMap(m -> m.values().stream().flatMap(Collection::stream)).
                    collect(toMap(UslDisp::getIdCase, UslDisp::getIdPac, (idCase1, idCase2) -> idCase1)));
            idCaseIdPacCompoundList.add(idPacMap);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getPatientsQuantityHeading());
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), patientsQuantityStructUnit, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getCasesQuantityHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), casesQuantityStructUnit, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getUslQuantityHeading() + ":");
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), uslQuantityStructUnit, 1);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), summ);
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleDoubleBoldRightBottomBordered(), sumStructUnit);
            TableVerificationDisp.addToSumVxls(sumStructUnit);
            message.append(writeStructuralUnitTables(sheet, codeMo, rowNr, structuralUnitEntry));
        }
        return message;
    }

    public static String writeStructuralUnitTables(XSSFSheet sheet, String codeMo, AtomicInteger rowNr, Map.Entry<String, Map<String, Map<String, List<UslDisp>>>> entry) {
        logger.info("public static String writeStructuralUnitTables(XSSFSheet sheet, String codeMo, AtomicInteger rowNr, Map.Entry<String, Map<String, Map<String, List<UslDisp>>>> entry)");
        StringBuilder message = new StringBuilder("");
        for (Map.Entry<String, Map<String, List<UslDisp>>> otdEntry : entry.getValue().entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors.toCollection(LinkedHashSet::new))) {
            List<UslDisp> uslDispListOtd = otdEntry.getValue().values().stream().flatMap(Collection::stream).collect(Collectors.toList());
            int uslQuantityOtd = (int) uslDispListOtd.stream().map(UslDisp::getIdCase).distinct().count();
            double sumOtd =  uslDispListOtd.stream().map(u->Double.valueOf(u.getSumVusl())).mapToDouble(s -> s).sum();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleLeftBottom(), otdEntry.getKey());
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleCenterBottomBordered(), Xls.getUslCodeHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleCenterBottomBordered(), Xls.getUslNameHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleCenterBottomBordered(), Xls.getUslQuantityHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleCenterBottomBordered(), Xls.getTarifHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 4, ExcelDesign.getStyleCenterBottomBordered(), Xls.getSummRUR());
            writeOtd(sheet, rowNr, otdEntry, message);
            writeCytologyForOpochMb(sheet, rowNr, codeMo);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleIntBoldLeftBottomBordered(), Xls.getTotalInDepartmentHeading());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleIntBoldLeftBottomBordered(), "");
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleIntBoldRightBottomBordered(), uslQuantityOtd);
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleIntBoldLeftBottomBordered(), "");
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 4, ExcelDesign.getStyleDoubleBoldRightBottomBordered(), sumOtd);
        }
        return message.toString();
    }

    public static void writeOtd(XSSFSheet sheet, AtomicInteger rowNr, Map.Entry<String, Map<String, List<UslDisp>>> otdEntry, StringBuilder message) {
        logger.info("public static void writeOtd(XSSFSheet sheet, AtomicInteger rowNr, Map.Entry<String, Map<String, List<UslDisp>>> otdEntry, StringBuilder message)");
        otdEntry.getValue().values().stream().sorted(Comparator.comparing(list -> (list.get(0)).getnmy())).forEach(listUsl -> {
            String uslCode = listUsl.get(0).getnmy();
            String uslName = listUsl.get(0).getNameUsl();
            Map<Double, List<UslDisp>> tarifList = listUsl.stream().collect(groupingBy(UslDisp::getTarif));
            message.append(writeOtdTable(sheet, otdEntry.getKey(), rowNr, tarifList, uslCode, uslName));
        });
    }

    public static String writeOtdTable(XSSFSheet sheet, String department, AtomicInteger rowNr, Map<Double, List<UslDisp>> tarifList, String uslCode, String uslName) {
        logger.info("public static String writeOtdTable(XSSFSheet sheet, String department, AtomicInteger rowNr, Map<Double, List<UslDisp>> tarifList, String uslCode, String uslName)");
        StringBuilder message = new StringBuilder("");
        for (Map.Entry<Double, List<UslDisp>> tarifUslEntry : tarifList.entrySet()) {
            double tarif = tarifUslEntry.getKey();
            double sumVusl = tarifUslEntry.getValue().stream().mapToDouble(u -> Double.parseDouble(u.getSumVusl())).sum();
            int uslQuantity = tarifUslEntry.getValue().size();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottomBordered(), uslCode);
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleLeftBottomBordered(), uslName);
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleRightBottomBordered(), uslQuantity);
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), tarif);
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 4, ExcelDesign.getStyleDoubleRightBottomBordered(), sumVusl);
            if (uslCode.equals(CYTOLOGY_USL_CODE))
                cytologyUslQuantity += uslQuantity;
            message.append(TableVerificationDisp.checkUslSum(department, uslCode, Optional.of(tarif), uslQuantity, sumVusl));
        }
        return message.toString();
    }

    public static void writeCytologyForOpochMb(XSSFSheet sheet, AtomicInteger rowNr, String codeMo) {
        logger.info("public static void writeCytologyForOpochMb(XSSFSheet sheet, AtomicInteger rowNr, String codeMo)");
        if (codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.OPOCH_MB)) && InvoiceData.getXmlFileTitlePrefix().equals(XmlPrefix.DP.getName())) {
            sheet.addMergedRegion(new CellRangeAddress(rowNr.addAndGet(1), rowNr.get(), 0, 4));
            ExcelDesign.createCellString(sheet.createRow(rowNr.get()), 0, ExcelDesign.getStyleCenterBottomBordered(), "в т.ч. по межучрежденческим расчетам: ");
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottomBordered(), CYTOLOGY_USL_CODE);
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleLeftBottomBordered(), CYTOLOGY_USL_NAME);
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottomBordered(), cytologyUslQuantity, 2);
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottomBordered(), CYTOLOGY_TARIF, 3);
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottomBordered(), CYTOLOGY_TARIF * cytologyUslQuantity, 4);
        }
    }

    static XSSFSheet createDuplicatesXls(XSSFWorkbook excelWorkbook, String schetNr, LocalDate date, HashMap<String, String> idCaseIdPacMap) {
        logger.info("static XSSFSheet createDuplicatesXls(XSSFWorkbook excelWorkbook, String schetNr, LocalDate date, HashMap<String, String> idCaseIdPacMap)");
        duplicatesQuantity = idCaseIdPacMap.size();
        String date1 = date.format(ExcelDesign.getDayMonthYearFormatter());
        XSSFSheet sheet = excelWorkbook.createSheet(Xls.getDuplicates());
        XSSFRow row = sheet.createRow((short) 1);
        AtomicInteger rowNr = new AtomicInteger(row.getRowNum());
        ExcelDesign.createCellString(sheet.createRow(rowNr.get()), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getDuplicates() + " по счету-фактуре № " + schetNr + Xls.getFrom());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleRightBottom(), date1);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottomBordered(), String.valueOf(Tag.IDCASE));
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleBoldLeftBottomBordered(), String.valueOf(Tag.ID_PAC));
        for (Map.Entry<String, String> idCaseIdPacEntry : idCaseIdPacMap.entrySet()) {
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottomBordered(), idCaseIdPacEntry.getKey());
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleLeftBottomBordered(), idCaseIdPacEntry.getValue());
        }
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleItalicBoldLeftBottomBordered(), Xls.getDuplicatesQuantityTotalHeading());
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldCenterBottomBordered(), idCaseIdPacMap.size(), 1);
        return sheet;
    }

    public static void createDuplicatesFile() throws IOException {
        logger.info("public static void createDuplicatesFile()");
        resetIdCaseIdPacCompoundList();
        if (InvoiceData.getFilialAvailability()) {
            XSSFWorkbook workbookDuplicates = new XSSFWorkbook();
            ExcelDesign.defineStyles(workbookDuplicates);
            createDuplicatesXls(workbookDuplicates, InvoiceData.getInvoiceNr(), InvoiceData.getLocalDate(), Operations.getDuplicateIdCasesIdPacs(idCaseIdPacCompoundList));
            fileDuplicatesName = Xls.getDuplicates().toLowerCase() + "_" + InvoiceData.getInvoiceNr() + "_" + ExcelDesign.getDayMonthYearFormatter().format(InvoiceData.getLocalDate()) + Xls.getXls();
            FileOutputStream fileOutputDuplicates = new FileOutputStream(FxDesign.getOutputFolder() + fileDuplicatesName);
            workbookDuplicates.write(fileOutputDuplicates);
        }
    }

    public static String getFileInvoiceName() {
        return fileInvoiceName;
    }

    public static String getFileDuplicatesName() {
        return fileDuplicatesName;
    }

    public static void resetIdCaseIdPacCompoundList() {
        idCaseIdPacCompoundList.clear();
    }

    public static int getDuplicatesQuantity() {
        return duplicatesQuantity;
    }
}
