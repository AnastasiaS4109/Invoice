package com.invoice.osn_onko_inogorod.xls;

import com.invoice.main.*;
import com.invoice.main.design.ExcelDesign;
import com.invoice.main.design.FxDesign;
import com.invoice.main.message.Xls;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.osn_onko_inogorod.maps.UslMap;
import com.invoice.osn_onko_inogorod.usl.Usl;
import com.invoice.osn_onko_inogorod.xml.XmlProcessing;
import com.invoice.osn_onko_inogorod.verification.TableVerification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.*;
import java.io.*;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class XlsExport {
    private static final Logger logger = LogManager.getLogger(XlsExport.class);
    static String invoiceName;

    public static StringBuilder createInvoice(File selectedFile) throws IOException, SQLException {
        logger.info("public static StringBuilder createInvoice(File selectedFile)");
        StringBuilder message = new StringBuilder("");
        XSSFWorkbook workbook = new XSSFWorkbook();
        ExcelDesign.defineStyles(workbook);
        message.append(XmlProcessing.processZapList(selectedFile.getAbsolutePath()));
        message.append(UslMap.buildMapFromUslList().toString());
        if (!message.toString().isEmpty())
            return message;
        else {
            message.append(createInvoice(workbook));
            invoiceName = Xls.getInvoice_() + InvoiceData.getXmlFileTitlePrefix() + "_" + InvoiceData.getCodeMo() + "_" +
                    ExcelDesign.getDayMonthYearFormatter().format(InvoiceData.getLocalDate()) + Xls.getXls();
            FileOutputStream fileOut = new FileOutputStream(FxDesign.getOutputFolder() + invoiceName);
            workbook.write(fileOut);
            fileOut.close();
            return message;
        }
    }

    static String createInvoice(XSSFWorkbook workbook) throws SQLException {
        logger.info("static String createInvoice(XSSFWorkbook workbook)");
        XSSFSheet sheet = workbook.createSheet(Xls.getInvoice());
        XSSFRow row = sheet.createRow((short) 1);
        AtomicInteger rowNr = new AtomicInteger(row.getRowNum());
        InvoiceData.writeXlsFileHeader(sheet, row, rowNr, InvoiceData.getInvoiceNr(), InvoiceData.getNameMo(),
                InvoiceData.getLocalDate(), InvoiceData.getYear(), TableVerification.getSumVxml());
        if (PerCapita.getHmPerCapita(InvoiceData.getXmlFileTitlePrefix())) {
            PerCapita.writeSummaryTablePerCapita(sheet, rowNr);
        }
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getPatientsQuantityTotalHeading());
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), XmlProcessing.getPatientsQuanity(), 1);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getCasesQuantityTotalHeading());
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), XmlProcessing.getSlQuanity(), 1);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getUslQuantityTotalHeading());
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), XmlProcessing.getUslQuantity(), 1);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getOperationsQuantityTotalHeading());
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), XmlProcessing.getOperationQuanity(), 1);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getKsgKpgQuantityTotal());
        ExcelDesign.createCellInteger(sheet.getRow(rowNr.get()), ExcelDesign.getStyleIntBoldRightBottom(), XmlProcessing.getKsgKpgQuanity(), 1);
        String summ = Xls.getSummRURTotal();

        StringBuilder messageInvoice = new StringBuilder("");
        TableVerification.resetToZeroSumVxls();
        TableVerification.resetToZeroSumUxls();
        String codeMo = InvoiceData.getCodeMo();
        messageInvoice.append(writeInvoiceData(sheet, codeMo, rowNr, summ));

        messageInvoice.append(TableVerification.verifySums());

        Xls.setMainDoctorHeading(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(3)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getMainDoctorHeading());
        Xls.setChiefAccountantHeading(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getChiefAccountantHeading());
        Xls.setLocusSigilli(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getLocusSigilli());
        return messageInvoice.toString();
    }

    public static String writeInvoiceData(XSSFSheet sheet, String codeMo, AtomicInteger rowNr, String summ) throws SQLException {
        logger.info("public static String writeInvoiceData(XSSFSheet sheet, String codeMo, AtomicInteger rowNr, String summ)");
        StringBuilder message = new StringBuilder("");
        int n = 0;
        for (Map.Entry<Department, Map<String, Map<String, Map<String, List<Usl>>>>> entry : UslMap.getUslMap().entrySet()) {
            n++;
            Department department = entry.getKey();
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(3)), 0, ExcelDesign.getStyleBoldLeftBottom(), n + ") " + department.getName());
            Map<String, Map<String, Map<String, List<Usl>>>> departmentMap = entry.getValue();
            message.append(writeDepartmentData(sheet, codeMo, department, departmentMap, rowNr, summ));
        }
        return message.toString();
    }

    public static String writeDepartmentData(XSSFSheet sheet, String codeMo,
                                             Department department, Map<String, Map<String, Map<String, List<Usl>>>> departmentMap,
                                             AtomicInteger rowNr, String summ) throws SQLException {
        logger.info("public static String writeDepartmentData(XSSFSheet sheet, String codeMo, Department department, Map<String, Map<String,Map<String,List<Usl>>>> departmentMap, AtomicInteger rowNr, String summ)");
         String message = "";
        if (department.equals(Department.CLINIC_VISITING) || department.equals(Department.CLINIC_URGENT) || department.equals(Department.CLINIC_CONSULTING) ||
                department.equals(Department.DIAGNOSTICS) || department.equals(Department.DISPENSARY_OBSERVATION)) {
            message = XlsExportVisitingConsultingUrgentDiagDisp.writeData(sheet, department, rowNr, departmentMap,
                    PerCapita.getHmPerCapitaVisting(InvoiceData.getXmlFileTitlePrefix(), department) ? TableVerification.getSumPodXml() : 0.00);
        } else if (department.equals(Department.FAPS)) {
            message = XlsExportFaps.writeData(sheet, department, rowNr, departmentMap, InvoiceData.getPerCapitaStandard() ?
                    TableVerification.getSumFapXml() : 0.00);
        } else if (department.equals(Department.STOMATOLOGY)) {
            XlsExportStomatology.writeData(sheet, department, rowNr, departmentMap);
        } else if (department.equals(Department.HOSPITAL) || department.equals(Department.DAY_HOSPITAL_BY_HOSPITAL) || department.equals(Department.DAY_HOSPITAL_BY_CLINIC)) {
            XlsExportHospital.writeData(codeMo, sheet, department, rowNr, departmentMap);
        } else if (department.equals(Department.AMBULANCE) || department.equals(Department.ADDITIONAL_SUM)) {
            ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), summ);
            if (PerCapita.getHmPerCapita(InvoiceData.getXmlFileTitlePrefix()))
                PerCapita.setTotalDepartmentSums(sheet, department, 0.00);
        }
        return message;
    }

    public static String getNameUsl(Department department, String nmy, String nameUsl) {
        String uslNameInv = null;
        if (department.equals(Department.CLINIC_VISITING)) {
            if (nmy.equals("001005") || nmy.equals("001105")) {
                uslNameInv = nameUsl + ". Взрослые и Дети";
            } else if (nmy.startsWith("001")) {
                uslNameInv = nameUsl + ". Взрослые";
            } else if (nmy.startsWith("101")) {
                uslNameInv = nameUsl + ". Дети";
            }
        } else uslNameInv = nameUsl;
        return uslNameInv;
    }

    public static String getInvoiceFileName() {
        return invoiceName;
    }

}
