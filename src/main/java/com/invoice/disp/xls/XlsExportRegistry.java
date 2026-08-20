package com.invoice.disp.xls;

import com.invoice.disp.Patient;
import com.invoice.disp.usl.UslDisp;
import com.invoice.disp.verification.TableVerificationDisp;
import com.invoice.main.*;
import com.invoice.main.design.ExcelDesign;
import com.invoice.main.design.FxDesign;
import com.invoice.main.enumeration.MedicalOrganization;
import com.invoice.main.enumeration.Tag;
import com.invoice.main.message.Xls;
import com.invoice.osn_onko_inogorod.verification.TableVerification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class XlsExportRegistry {
    private static final Logger logger = LogManager.getLogger(XlsExportRegistry.class);
    static String fileRegistryName;

    public static String createRegistry(File fileL, List<UslDisp> listUsl) throws IOException, SQLException {
        logger.info("public static String createRegistry(File fileL, List<UslDisp> listUsl)");
        XSSFWorkbook workbook = new XSSFWorkbook();
        ExcelDesign.defineStyles(workbook);
        Document lmFileNode = Operations.getXmlFromLocalSystem(fileL.getAbsolutePath());
        NodeList persNodes = lmFileNode.getElementsByTagName("PERS");
        List<Patient> patientList = createPatientList(persNodes);
        String messageSumsRegistryCheck = createRegistryXls(workbook, InvoiceData.getNameMo(), InvoiceData.getAddressMo(), InvoiceData.getYear(), listUsl, patientList);
        fileRegistryName = "реестр_" + InvoiceData.getXmlFileTitlePrefix() + "_" + InvoiceData.getCodeMo() + "_" + ExcelDesign.getDayMonthYearFormatter().format(InvoiceData.getLocalDate()) + ".xls";
        FileOutputStream fileOut = new FileOutputStream(FxDesign.getOutputFolder() + fileRegistryName);
        workbook.write(fileOut);
        return messageSumsRegistryCheck;
    }

    static String createRegistryXls(XSSFWorkbook excelWorkbook, String clinic, String clinicAddress, String year, List<UslDisp> listUsl, List<Patient> listPatient) {
        logger.info("static String createRegistryXls(XSSFWorkbook excelWorkbook, String clinic, String clinicAddress, String year, List<UslDisp> listUsl, List<Patient> listPatient)");
        XSSFSheet sheet = excelWorkbook.createSheet("Реестр");
        XSSFRow row = sheet.createRow((short) 1);
        AtomicInteger rowNr = new AtomicInteger(row.getRowNum());
        sheet.addMergedRegion(new CellRangeAddress(rowNr.get(), rowNr.get(), 0, 11));
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 0, ExcelDesign.getStyleLeftBottom(), "Реестр счетов на оплату проведенных медицинских осмотров за " + InvoiceData.getMonthName() + " месяц " + year + " года.");
        XSSFRow row1 = sheet.createRow(rowNr.addAndGet(2));
        ExcelDesign.createCellString(row1, 0, ExcelDesign.getStyleLeftBottom(), clinic);
        sheet.addMergedRegion(new CellRangeAddress(rowNr.get(), rowNr.get(), 0, 5));
        sheet.addMergedRegion(new CellRangeAddress(rowNr.get(), rowNr.get(), 6, 11));
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 6, ExcelDesign.getStyleLeftBottom(), clinicAddress);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleLeftBottomBordered(), "№");
        int column = 0;
        writeTableHeader(sheet, rowNr, column);
        TableVerificationDisp.resetToZeroSumVxls();
        double sumTotal = writeRegistryTable(sheet, rowNr, listUsl, listPatient);
        TableVerification.resetToZeroSumVxls();
        TableVerificationDisp.addToSumVxls(sumTotal);
        String codeMo = InvoiceData.getCodeMo();
        String messageSumCheck = TableVerificationDisp.verifySumV();
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 9, ExcelDesign.getStyleBoldLeftBottom(), "Итого по счету");
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 10, ExcelDesign.getStyleDoubleBoldLeftBottom(), sumTotal);
        Xls.setMainDoctorHeading(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(3)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getMainDoctorHeading());
        Xls.setChiefAccountantHeading(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(2)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getChiefAccountantHeading());
        Xls.setLocusSigilli(codeMo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getLocusSigilli());
        return messageSumCheck;
    }

    public static void writeTableHeader(XSSFSheet sheet, AtomicInteger rowNr, int column) {
        logger.info("public static void writeTableHeader(XSSFSheet sheet, AtomicInteger rowNr, int column)");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "ФИО");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "Пол");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "Дата рождения");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "Адрес");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "Полис СМО");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "СНИЛС");
        if (InvoiceData.getCodeMo().equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.NEV_MB)))
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "Диагноз");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "Код услуги");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "Наименование услуги");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "Дата выписки");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleCenterBottomBordered(), "Сумма");
    }

    public static double writeRegistryTable(XSSFSheet sheet, AtomicInteger rowNr, List<UslDisp> listUsl, List<Patient> listPatient) {
        logger.info("public static double writeRegistryTable(XSSFSheet sheet, AtomicInteger rowNr, List<UslDisp> listUsl, List<Patient> listPatient)");
        double sumTotal = 0;
        for (int i = 0; i < listPatient.size(); i++) {
            Patient patient = listPatient.get(i);
            String dateOfBirth = ExcelDesign.getDayMonthYearFormatter().format(LocalDate.parse(patient.getDateOfBirth()));
            UslDisp usl = listUsl.stream().filter(u -> u.getIdPac().equals(patient.getIdPac())).findFirst().orElse(null);
            if (usl != null) {
                String nPolis = usl.getNpolis();
                String diag = usl.getDs1();
                String nmy = usl.getnmy();
                String nameUsl = usl.getNameUsl();
                String dateOut = ExcelDesign.getDayMonthYearFormatter().format(usl.getLocalDate());
                double sumM = usl.getSumM();
                String gender = Operations.getCodeGenderNameMap().get(patient.getW().substring(0, 1));
                int column = 0;
                writeRegistryLine(sheet, i, rowNr, column, patient, gender, dateOfBirth, nPolis,
                        diag, nmy, nameUsl, dateOut, sumM);
                sumTotal += sumM;
            }
        }
        return sumTotal;
    }

    public static void writeRegistryLine(XSSFSheet sheet, int i, AtomicInteger rowNr, int column, Patient patient, String gender, String dateOfBirth, String nPolis,
                                         String diag, String nmy, String nameUsl, String dateOut, double sumM) {
        logger.info("public static void writeRegistryLine(XSSFSheet sheet, int i, AtomicInteger rowNr, int column, Patient patient, String gender, String dateOfBirth," +
                " String nPolis, String diag, String nmy, String nameUsl, String dateOut, double sumM)");
        ExcelDesign.createCellInteger(sheet.createRow(rowNr.addAndGet(1)), ExcelDesign.getStyleLeftBottomBordered(), i + 1, 0);
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), (patient.getFam() + " " + patient.getIm() + " " + patient.getOt()));
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), gender.substring(0, 1));
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), dateOfBirth);
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), "");
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), nPolis);
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), "");
        if (InvoiceData.getCodeMo().equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.NEV_MB)))
            ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), diag);
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), nmy);
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), nameUsl);
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleLeftBottomBordered(), dateOut);
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), ++column, ExcelDesign.getStyleDoubleLeftBottomBordered(), sumM);

    }

    public static List<Patient> createPatientList(NodeList persNodes) {
        logger.info("public static List<Patient> createPatientList(NodeList persNodes)");
        List<Patient> patientList = new LinkedList<>();
        for (int i = 0; i < persNodes.getLength(); i++) {
            Element person = (Element) persNodes.item(i);
            String idPac = getPersonRequisite(person, Tag.ID_PAC);
            String fam = getPersonRequisite(person, Tag.FAM);
            String im = getPersonRequisite(person, Tag.IM);
            String ot = getPersonRequisite(person, Tag.OT);
            String w = getPersonRequisite(person, Tag.W);
            String dr = getPersonRequisite(person, Tag.DR);
            patientList.add(new Patient(idPac, fam, im, ot, w, dr));
        }
        return patientList;
    }

    public static String getPersonRequisite(Element person, Tag tag) {
        NodeList persIdPacNodeList = person.getElementsByTagName(tag.toString());
        return (persIdPacNodeList.getLength() == 0) ? "" : persIdPacNodeList.item(0).getTextContent();
    }

    public static String getFileRegistryName() {
        return fileRegistryName;
    }
}
