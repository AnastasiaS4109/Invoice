package com.invoice.main;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;

import com.invoice.main.design.ExcelDesign;
import com.invoice.main.enumeration.MedicalOrganization;
import com.invoice.main.enumeration.Tag;
import com.invoice.main.enumeration.Town;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.main.message.Xls;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import static java.util.Map.entry;

public class InvoiceData {
    private static final Logger logger = LogManager.getLogger(InvoiceData.class);
    private static String year = "";
    private static String invoiceNr = "";
    private static int month = 0;
    private static String codeMo = "";
    private static LocalDate localDate;
    private static double sumVxml = 0.0;
    private static String nameMo;
    private static String addressMo;
    private static String monthName;
    static String filial = "";
    static String xmlFileTitlePrefix = null;
    static String headMedicalOrganization = "";
    static ArrayList<String> filialNameSuffixes = new ArrayList<>();
    static boolean lpu1NameContains = false;
    static boolean perCapitaStandard = false;


    private static boolean filialsAvailability;

    public static String getYear() {
        return year;
    }

    public static String getInvoiceNr() {
        return invoiceNr;
    }

    public static int getMonth() {
        return month;
    }

    public static String getCodeMo() {
        return codeMo;
    }

    public static LocalDate getLocalDate() {
        return localDate;
    }

    public static double getSumVxml() {
        return sumVxml;
    }


    public static String getNameMo() {
        return nameMo;
    }

    public static void setAddressMo(String addrMo) {
        addressMo = addrMo;
    }

    public static String getAddressMo() {
        return addressMo;
    }


    public static void setMonthName(int month) {
        monthName = (month == 5) ? Month.of(5).getDisplayName(TextStyle.SHORT_STANDALONE, new Locale(Xls.getRU())) : Month.of(month).getDisplayName(TextStyle.SHORT, new Locale(Xls.getRU()));
    }

    public static String getMonthName() {
        return monthName;
    }

    public static void setXmlRequisites(File file) throws IOException, SQLException {
        logger.info("public static void setXmlRequisites(File file)");
        Document dXmlDoc = Operations.getXmlFromLocalSystem(file.getAbsolutePath());
        year = ((Element) dXmlDoc.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.YEAR.toString()).item(0).getTextContent();
        invoiceNr = ((Element) dXmlDoc.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.NSCHET.toString()).item(0).getTextContent();
        month = Integer.parseInt(((Element) dXmlDoc.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.MONTH.toString()).item(0).getTextContent());
        setMonthName(month);
        codeMo = ((Element) dXmlDoc.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.CODE_MO.toString()).item(0).getTextContent();
        nameMo = Operations.getNameMo(codeMo);
        CharSequence date = ((Element) dXmlDoc.getElementsByTagName(Tag.SCHET.toString()).item(0)).getElementsByTagName(Tag.DSCHET.toString()).item(0).getTextContent();
        localDate = LocalDate.parse(date, ExcelDesign.getYearMonthDayFormatter());
        sumVxml = Double.parseDouble(((Element) dXmlDoc.getElementsByTagName(Tag.SCHET.toString()).item(0)).
                getElementsByTagName(Tag.SUMMAV.toString()).item(0).getTextContent());
        addressMo = Operations.getAddress(InvoiceData.getCodeMo());
    }


    public static void writeXlsFileHeader(XSSFSheet sheet, XSSFRow row, AtomicInteger rowNr, String invoiceNr, String mo, LocalDate date, String year, double sumV) {
        logger.info("public static void writeXlsFileHeader(XSSFSheet sheet, XSSFRow row, AtomicInteger rowNr, String invoiceNr, String mo, LocalDate date, String year, double sumV)");
        String date1 = date.format(ExcelDesign.getDayMonthYearFormatter());
        sheet.addMergedRegion(new CellRangeAddress(rowNr.get(), rowNr.get(), 0, 1));
        sheet.addMergedRegion(new CellRangeAddress(rowNr.get() + 1, rowNr.get() + 1, 0, 1));
        sheet.addMergedRegion(new CellRangeAddress(rowNr.get() + 2, rowNr.get() + 2, 0, 1));
        ExcelDesign.createCellString(row, 0, ExcelDesign.getStyleLeftBottom(), Xls.getMedicalOrganization());
        ExcelDesign.createCellString(row, 2, ExcelDesign.getStyleBoldLeftBottom(), mo);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getInvoiceNr() + invoiceNr + Xls.getFrom());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleRightBottom(), date1);
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleLeftBottom(), Xls.getForRenderedMedicalServicesForLocalPatientsForTimeperiod());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleRightBottom(), getMonthName());
        ExcelDesign.createCellString(sheet.getRow(rowNr.get()), 3, ExcelDesign.getStyleRightBottom(), String.valueOf(year));
        ExcelDesign.createCellString(sheet.createRow(rowNr.addAndGet(1)), 0, ExcelDesign.getStyleBoldLeftBottom(), Xls.getTotalSumHeading());
        ExcelDesign.createCellDouble(sheet.getRow(rowNr.get()), 2, ExcelDesign.getStyleDoubleBoldRightBottom(), sumV);
    }

    static final LinkedHashMap<MedicalOrganization, String> MO_ABBREVIATION_CODE_MAP = new LinkedHashMap<>(Map.ofEntries(entry(MedicalOrganization.PMB, "600048"),
            entry(MedicalOrganization.PPC, "600006"), entry(MedicalOrganization.POKOD, "600002"), entry(MedicalOrganization.OPOCH_MB, "600042"),
            entry(MedicalOrganization.SEBEZH_RB, "600052"), entry(MedicalOrganization.GD_RB, "600033"), entry(MedicalOrganization.PECH_RB, "600045"),
            entry(MedicalOrganization.BEZH_MB, "600031"), entry(MedicalOrganization.NOVOS_MB, "600041"), entry(MedicalOrganization.KVD, "600003"),
            entry(MedicalOrganization.NEV_MB, "600039"), entry(MedicalOrganization.STRUGO_KR_MB, "600053"), entry(MedicalOrganization.PORH_MB, "600047"),
            entry(MedicalOrganization.PGKB, "600007"), entry(MedicalOrganization.POIKB, "600135"), entry(MedicalOrganization.DOKB, "600015"),
            entry(MedicalOrganization.PUSHKIN_MB, "600050")));


    public static void setFilial() {
        logger.info("public static void setFilial()");
        if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PMB))) {
            filial = Town.PALKINO.getName();
        } else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PPC))) {
            filial = "";
        } else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.POKOD)))
            filial = Town.VLUKI.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.GD_RB)))
            filial = "";
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.OPOCH_MB)))
            filial = Town.KRASNOGORODSK.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.SEBEZH_RB)))
            filial = Town.IDRIZA.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PECH_RB)))
            filial = "";
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.BEZH_MB)))
            filial = Town.LOKNYA.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.NOVOS_MB)))
            filial = Town.PUSTOSHKA.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.KVD)))
            filial = Town.VLUKI.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.NEV_MB)))
            filial = Town.USVYATY.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.STRUGO_KR_MB)))
            filial = Town.PLUSSA.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PORH_MB)))
            filial = Town.DNO.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.POIKB)))
            filial = Town.VLUKI.getName();
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PUSHKIN_MB)))
            filial = Town.NOVORZHEV.getName();
    }

    public static String getFilial() {
        return filial;
    }

    public static void setXmlFileTitlePrefix(String xmlFileTitlePref) {
        xmlFileTitlePrefix = xmlFileTitlePref;
    }

    public static String getXmlFileTitlePrefix() {
        return xmlFileTitlePrefix;
    }

    public static LinkedHashMap<MedicalOrganization, String> getMoAbbreviationCodeMap() {
        return MO_ABBREVIATION_CODE_MAP;
    }

    public static void setPerCapitaStandard() {
        logger.info("public static void setPerCapitaStandard()");
        String codeMo = getCodeMo();
        String xmlFileTitlePrefix = InvoiceData.getXmlFileTitlePrefix();
        if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PMB))) {
            if (xmlFileTitlePrefix.equals(XmlPrefix.HM.getName()) || xmlFileTitlePrefix.equals(XmlPrefix.CM.getName()))
                perCapitaStandard = true;
            else if (xmlFileTitlePrefix.equals(XmlPrefix.RM.getName()) || xmlFileTitlePrefix.equals(XmlPrefix.CR.getName()))
                perCapitaStandard = false;
        } else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.POKOD))) perCapitaStandard = false;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PPC)))
            perCapitaStandard = false;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.GD_RB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.OPOCH_MB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.SEBEZH_RB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.BEZH_MB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.NOVOS_MB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.KVD)))
            perCapitaStandard = false;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.NEV_MB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.STRUGO_KR_MB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PECH_RB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PORH_MB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PGKB)))
            perCapitaStandard = false;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.POIKB)))
            perCapitaStandard = false;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.DOKB)))
            perCapitaStandard = false;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.PUSHKIN_MB)))
            perCapitaStandard = true;
        else if (codeMo.equals(MO_ABBREVIATION_CODE_MAP.get(MedicalOrganization.DED_RB)))
            perCapitaStandard = true;
    }

    public static boolean getPerCapitaStandard() {
        return perCapitaStandard;
    }


    public static void setHeadMedicalOrganization() {
        logger.info("public static void setHeadMedicalOrganization()");
        switch (codeMo) {
            case "600048":
                headMedicalOrganization = Town.PSKOV.getName();
                break;
            case "600006":
                headMedicalOrganization = Town.PSKOV.getName();
                break;
            case "600002":
                headMedicalOrganization = Town.PSKOV.getName();
                break;
            case "600033":
                headMedicalOrganization = Town.GDOV.getName();
                break;
            case "600052":
                headMedicalOrganization = Town.SEBEZH.getName();
                break;
            case "600042":
                headMedicalOrganization = Town.OPOCHKA.getName();
                break;
            case "600031":
                headMedicalOrganization = Town.BEZHANIZI.getName();
                break;
            case "600041":
                headMedicalOrganization = Town.NOVOSOKOLNIKI.getName();
                break;
            case "600003":
                headMedicalOrganization = Town.PSKOV.getName();
                break;
            case "600039":
                headMedicalOrganization = Town.NEVEL.getName();
                break;
            case "600053":
                headMedicalOrganization = Town.STRUGI_KRASNIE.getName();
                break;
            case "600045":
                headMedicalOrganization = Town.PECHORY.getName();
                break;
            case "600047":
                headMedicalOrganization = Town.PORHOV.getName();
                break;
            case "600007":
                headMedicalOrganization = Town.PSKOV.getName();
                break;
            case "600135":
                headMedicalOrganization = Town.PSKOV.getName();
                break;
            case "600015":
                headMedicalOrganization = Town.PSKOV.getName();
                break;
            case "600050":
                headMedicalOrganization = Town.PUSHKINSKIE_GORI.getName();
                break;
            case "600034":
                headMedicalOrganization = Town.PUSHKINSKIE_GORI.getName();
                break;
        }
    }

    public static String getHeadMedicalOrganization() {
        return headMedicalOrganization;
    }

    public static void setLpu1NameSuffixes() {
        logger.info("public static void setLpu1NameSuffixes()");
        switch (codeMo) {
            case "600048":
                filialNameSuffixes.add("Палкин");
                break;
            case "600002":
                filialNameSuffixes.add("ПОКОДВЛ");
                break;
            case "600052":
                filialNameSuffixes.add("Идриц");
                break;
            case "600031":
                filialNameSuffixes.add("Локня");
                break;
            case "600041":
                filialNameSuffixes.add("Пустош");
                break;
            case "600003":
                filialNameSuffixes.add("В Луки");
                break;
            case "600039":
                filialNameSuffixes.add("Усвяты");
                break;
            case "600053":
                filialNameSuffixes.add("Плюсса");
                break;
            case "600047":
                filialNameSuffixes.add("Дно");
                break;
            case "600042":
                filialNameSuffixes.add("Красногородск");
                break;
            case "600135":
                filialNameSuffixes.add("В Луки");
                break;
            case "600050":
                filialNameSuffixes.add("Новоржев");
                break;
        }
    }

    public static boolean lpu1NameIsFilial(String codeMo, String lpu1Name) {
        logger.info("public static boolean lpu1NameIsFilial(String codeMo, String lpu1Name)");
        switch (codeMo) {
            case "600048":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600002":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600052":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600031":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600041":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600003":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600039":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600053":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600047":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600042":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600135":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;
            case "600050":
                lpu1NameContains = lpu1Name.contains(filialNameSuffixes.get(0));
                break;

        }
        return lpu1NameContains;
    }


    public static void setFilialAvailability() {
        logger.info("public static void setFilialAvailability()");
        if (codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.PMB)) || codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.POKOD)) ||
                codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.SEBEZH_RB)) || codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.OPOCH_MB)) ||
                codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.BEZH_MB)) || codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.NOVOS_MB)) ||
                codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.KVD)) || codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.NEV_MB)) ||
                codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.STRUGO_KR_MB)) || codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.PORH_MB))
                || codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.POIKB)) || codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.PUSHKIN_MB))) {
            filialsAvailability = true;
        } else if (codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.GD_RB)) || codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.PECH_RB)) ||
                codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.PPC)) || codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.DOKB)) ||
                codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.PGKB))) {
            filialsAvailability = false;
        }
    }

    public static boolean getFilialAvailability() {
        return filialsAvailability;
    }

    public static void setFilialData() {
        logger.info("public static void setFilialData()");
        InvoiceData.setFilialAvailability();
        InvoiceData.setHeadMedicalOrganization();
        InvoiceData.setLpu1NameSuffixes();
        InvoiceData.setFilial();
    }

    public static boolean getFilePrefixStartsWithHmCmRmCr() {
        return xmlFileTitlePrefix.equals(XmlPrefix.HM.toString()) || xmlFileTitlePrefix.equals(XmlPrefix.CM.toString()) ||
                xmlFileTitlePrefix.equals(XmlPrefix.RM.getName().toString()) || xmlFileTitlePrefix.equals(XmlPrefix.CR.getName().toString());
    }

    public static boolean getFilePrefixStartsWithTmTr() {
        return xmlFileTitlePrefix.equals(XmlPrefix.TM.toString()) || xmlFileTitlePrefix.equals(XmlPrefix.TR.toString());
    }

}
