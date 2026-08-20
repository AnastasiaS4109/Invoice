package com.invoice.vmp;

import com.invoice.main.*;
import com.invoice.main.design.ExcelDesign;
import com.invoice.main.design.FxDesign;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.*;
import com.invoice.main.message.Xls;
import org.apache.poi.ss.util.CellRangeAddress;

import java.io.*;
import java.net.URISyntaxException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

public class XlsExportVmp {
    private static final Logger logger = LogManager.getLogger(XlsExportVmp.class);
    static String invoiceName;
    static AtomicReference<String> messageSumCheck = new AtomicReference<>("");

    public static void resetMessageSumCheck() {
        messageSumCheck.set("");
    }

    public static AtomicReference<String> getMessageSumCheck() {
        resetMessageSumCheck();
        return messageSumCheck;
    }

    public static String getInvoiceName(){
        return invoiceName;
    }

    public static String createInvoice(File xmlFile) throws IOException, SQLException, URISyntaxException {
        logger.info("public static String createInvoice(File xmlFile)");
        String message = "";
        XSSFWorkbook workbook = new XSSFWorkbook();
        ExcelDesign.defineStyles(workbook);
        Operations.setMoCodeNameAddressMapFromXls(0, 1, 2, Operations.getMO());
        XmlProcessingVmp.resetListUsl();
        InvoiceData.setXmlRequisites(xmlFile);
        XmlProcessingVmp.processZapList(xmlFile.getAbsolutePath());
        List<UslVmp> listUsl = XmlProcessingVmp.getListUsl();
        TableVerificationVmp.setSumVxml(Double.valueOf(InvoiceData.getSumVxml()));
        String codeMo = InvoiceData.getCodeMo();
        LocalDate localDate = InvoiceData.getLocalDate();
        String xmlFileTitlePrefix = InvoiceData.getXmlFileTitlePrefix().toString();
        writeInvoice(workbook, InvoiceData.getCodeMo(), InvoiceData.getInvoiceNr(),
                Operations.getNameMo(codeMo), InvoiceData.getSumVxml(), localDate, InvoiceData.getYear(), listUsl);
        message = TableVerificationVmp.verifySumV(new AtomicReference<>(new StringBuilder("")));
        invoiceName = Xls.getInvoice_() + xmlFileTitlePrefix + "_" + codeMo + "_" + ExcelDesign.getDayMonthYearFormatter().format(localDate) + Xls.getXls();
        FileOutputStream fileOut = new FileOutputStream(FxDesign.getOutputFolder() + invoiceName);
        workbook.write(fileOut);
        fileOut.close();
        return message;
    }

    static XSSFSheet writeInvoice(XSSFWorkbook excelWorkbook, String codeMo, String nSchet, String nameMo,
                                  double sumV, LocalDate date, String year, List<UslVmp> uslList) throws SQLException {
        logger.info("static XSSFSheet writeInvoice(XSSFWorkbook excelWorkbook, String codeMo, String nSchet, String nameMo,\ndouble sumV, LocalDate date, String year, Map<String, Map<String, Map<String, List<UslVmp>>>> uslMap)");
        XSSFSheet sheet = excelWorkbook.createSheet(Xls.getInvoice());
        XSSFRow row = sheet.createRow((short) 1);
        AtomicInteger rowNr = new AtomicInteger(row.getRowNum());
        InvoiceData.writeXlsFileHeader(sheet, row, rowNr, nSchet, nameMo, date, year, sumV);
        sheet.addMergedRegion(new CellRangeAddress(rowNr.get(), rowNr.get(), 0, 1));
        sheet.addMergedRegion(new CellRangeAddress(rowNr.get() + 1, rowNr.get() + 1, 0, 1));
        sheet.addMergedRegion(new CellRangeAddress(rowNr.get() + 2, rowNr.get() + 2, 0, 1));
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), "4) Стационар");
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), "ФИЛИАЛ:");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleBoldLeftBottom(), "Cтационар");
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleLeftBottom(), "Кол-во пациентов:");
        int patientsQuantity = (int) uslList.stream().map(UslVmp::getIdPac).distinct().count();
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottom(), patientsQuantity, 1);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), "Случаи: ");
        int casesQuantity = (int) uslList.stream().map(UslVmp::getIdCase).distinct().count();
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottom(), casesQuantity, 1);

        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), "Койко-дни: ");
        int kDays = uslList.stream().map(UslVmp::getKdZ).mapToInt(d -> d).sum();
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottom(), kDays, 1);

        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), "Сумма: ");
        double sumTotal = uslList.stream().map(UslVmp::getSumM).mapToDouble(d -> d).sum();
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleDoubleRightBottom(), sumTotal);
         writeStructuralUnitTables(sheet, XmlProcessingVmp.buildUslMap(uslList), rowNr);
        TableVerificationVmp.setSumVxls(sumTotal);

        Xls.setMainDoctorHeading(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(3)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getMainDoctorHeading());
        Xls.setChiefAccountantHeading(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getChiefAccountantHeading());
        Xls.setLocusSigilli(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getLocusSigilli());
        return sheet;
    }

    public static void writeStructuralUnitTables(XSSFSheet sheet, Map<String, Map<String, List<UslVmp>>> structuralUnitMap, AtomicInteger rowNr) throws SQLException {
        logger.info("public static void writeStructuralUnitTables(XSSFSheet sheet, Map<String, Map<String, List<UslVmp>>> structuralUnitMap, AtomicInteger rowNr)");
        for (Map.Entry<String, Map<String, List<UslVmp>>> otdEntry : structuralUnitMap.entrySet()) {
            String otdCode = otdEntry.getKey();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleLeftBottom(),
                    otdCode + " " + Operations.getOtdNameMapT002().get(otdCode));
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleCenterBottomBordered(), "Код КСГ");
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 1, ExcelDesign.getStyleCenterBottomBordered(), "Кол-во случаев");
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleCenterBottomBordered(), "Кол-во к/д");
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleCenterBottomBordered(), "Сумма(руб)");
            writeOtdTables(otdEntry.getValue(), sheet, rowNr);
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleCenterBottom(), "Итого:");
            List<UslVmp> uslOtdList = otdEntry.getValue().values().stream().flatMap(Collection::stream).collect(Collectors.toList());
            int casesQuantityOtd = (int) uslOtdList.stream().map(UslVmp::getIdCase).distinct().count();
            int kdQuantityOtd = uslOtdList.stream().map(UslVmp::getKdZ).mapToInt(d -> d).sum();
            double sumOtd = uslOtdList.stream().map(UslVmp::getSumM).mapToDouble(d -> d).sum();
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), casesQuantityOtd, 1);
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntRightBottom(), kdQuantityOtd, 2);
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleDoubleRightBottom(), sumOtd);
        }
    }

    public static void writeOtdTables(Map<String, List<UslVmp>> otdMap, XSSFSheet sheet, AtomicInteger rowNr) {
        logger.info("public static void writeOtdTables(Map<String, List<UslVmp>> otdMap, XSSFSheet sheet, AtomicInteger rowNr)");
        for (Map.Entry<String, List<UslVmp>> uslEntry : otdMap.entrySet()) {
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottomBordered(), uslEntry.getKey());
            int casesQuantity = (int) uslEntry.getValue().stream().map(UslVmp::getIdCase).count();
            ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleRightBottomBordered(), casesQuantity, 1);
            int kDays = (int) uslEntry.getValue().stream().mapToDouble(UslVmp::getKdZ).sum();
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleIntRightBottomBordered(), kDays);
            double sumM = uslEntry.getValue().stream().mapToDouble(UslVmp::getSumM).sum();
            ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleDoubleRightBottomBordered(), sumM);
        }
    }

}
