package com.invoice.main;

import com.invoice.disp.verification.XmlVerificationDisp;
import com.invoice.main.enumeration.Tag;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.osn_onko_inogorod.verification.XmlVerificationOsn;
import com.invoice.vmp.XmlVerificationVmp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import java.io.File;

public class XmlVerification {
    private static final Logger logger = LogManager.getLogger(XmlVerification.class);
    private static final String THERE_IS_NO_ELEMENT = "Отсутствует элемент %s in xml\n";
    private static final String THERE_IS_NO_SUBELEMENT = "Отсутствует подэлемент %s in xml\n";
    private static final String SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY = "Значение подэлемента %s не должно быть пустым\n";
    private static final String THERE_IS_NO_SUBELEMENT_IN_ZAP = "Отсутствует подэлемент %s в элементе " + Tag.ZAP + " %s in xml\n";
    private static final String SUBELEMENT_VALUE_IN_ZAP_MUST_NOT_BE_EMPTY = "Значение подэлемента %s в элементе " + Tag.ZAP + " %s не должно быть пустым\n";
    public static String getThereIsNoSubelementInZap() {
        return THERE_IS_NO_SUBELEMENT_IN_ZAP;
    }

    public static String getSubelementValueInZapMustNotBeEmpty() {
        return SUBELEMENT_VALUE_IN_ZAP_MUST_NOT_BE_EMPTY;
    }

    public static String checkXmlStructure(File selectedFile) {
        logger.info("public static String checkXmlStructure(File selectedFile)");
        Document xmlFileNode = Operations.getXmlFromLocalSystem(selectedFile.getAbsolutePath());
        StringBuilder error = new StringBuilder("");
        InvoiceData.setXmlFileTitlePrefix(selectedFile.getName().substring(0,2));
        //Проверить элемент SCHET
        if (xmlFileNode.getElementsByTagName(Tag.SCHET.toString()).getLength() == 0) {
            error.append(String.format(THERE_IS_NO_ELEMENT, Tag.SCHET));
        } else {
            //Проверить наличие элементов ZAP
            error.append(verifyXmlSchet(xmlFileNode, InvoiceData.getXmlFileTitlePrefix()));
            NodeList zapList = xmlFileNode.getElementsByTagName(Tag.ZAP.toString());
            if (zapList.getLength() == 0) {
                error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.ZAP));
            } else {
                error.append(verifyZap(InvoiceData.getXmlFileTitlePrefix(),zapList));
            }
        }
        return error.toString();
    }

    public static String verifyXmlSchet(Document xmlFileNode, String xmlFileTitlePrefix) {
        logger.info("public static String verifyXmlSchet(Document xmlFileNode, String xmlFileTitlePrefix)");
        StringBuilder error = new StringBuilder("");
        Element schet = (Element) xmlFileNode.getElementsByTagName(Tag.SCHET.toString()).item(0);
        //Проверить наличие подэлемента SCHET.CODE_MO
        NodeList schetCodeMoList = schet.getElementsByTagName(Tag.CODE_MO.toString());
        if (schetCodeMoList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.SCHET + "." + Tag.CODE_MO));
        } else if (schetCodeMoList.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY, Tag.SCHET + "." + Tag.CODE_MO));
        }
        //Проверить наличие подэлемента SCHET.YEAR
        NodeList schetYearList = schet.getElementsByTagName(Tag.YEAR.toString());
        if (schetYearList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.SCHET + "." + Tag.YEAR));
        } else if (schetYearList.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY, Tag.SCHET + "." + Tag.YEAR));
        }
        //Проверить наличие подэлемента SCHET.MONTH
        NodeList schetMonthList = schet.getElementsByTagName(Tag.MONTH.toString());
        if (schetMonthList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.SCHET + "." + Tag.MONTH));
        } else if (schetMonthList.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY, Tag.SCHET + "." + Tag.MONTH));
        }
        //Проверить наличие подэлемента SCHET.NSCHET
        NodeList schetNschetList = schet.getElementsByTagName(Tag.NSCHET.toString());
        if (schetNschetList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.SCHET + "." + Tag.NSCHET));
        } else if (schetNschetList.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY, Tag.SCHET + "." + Tag.NSCHET));
        }
        //Проверить наличие подэлемента SCHET.DSCHET
        NodeList schetDschetList = schet.getElementsByTagName(Tag.DSCHET.toString());
        if (schetDschetList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.SCHET + "." + Tag.DSCHET));
        } else if (schetDschetList.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY, Tag.SCHET + "." + Tag.DSCHET));
        }
        //Проверить наличие подэлемента SCHET.SUMMAV
        NodeList schetSummaVlist = schet.getElementsByTagName(Tag.SUMMAV.toString());
        if (schetSummaVlist.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.SCHET + "." + Tag.SUMMAV));
        } else if (schetSummaVlist.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY, Tag.SCHET + "." + Tag.SUMMAV));
        }
        if (xmlFileTitlePrefix.equals(XmlPrefix.HM.getName())) {
            error.append(verifyXmlSums( schet, InvoiceData.getPerCapitaStandard()));
        }
        return error.toString();
    }

    public static String verifyXmlSums( Element schet, boolean perCapitaStandard) {
        logger.info("public static String verifyXmlSums(Element schet, boolean perCapitaStandard)");
        StringBuilder error = new StringBuilder("");
        if (perCapitaStandard) {
            //Проверить наличие подэлемента SCHET.SUM_POD
            NodeList schetSumPodList = schet.getElementsByTagName(Tag.SUM_POD.toString());
            if (schetSumPodList.getLength() == 0) {
                error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.SCHET + "." + Tag.SUM_POD));
            } else if (schetSumPodList.item(0).getTextContent().equals("")) {
                error.append(String.format(SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY, Tag.SCHET + "." + Tag.SUM_POD));
            }
            //Проверить наличие подэлемента SCHET.SUM_FAP
            NodeList schetSumFapList = schet.getElementsByTagName(Tag.SUM_FAP.toString());
            if (schetSumFapList.getLength() == 0) {
                error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.SCHET + "." + Tag.SUM_FAP));
            } else if (schetSumFapList.item(0).getTextContent().equals("")) {
                error.append(String.format(SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY, Tag.SCHET + "." + Tag.SUM_FAP));
            }
        }
        //Проверить наличие подэлемента SCHET.SUM_U
        NodeList schetSumUlist = schet.getElementsByTagName(Tag.SUM_U.toString());
        if (schetSumUlist.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT, Tag.SCHET + "." + Tag.SUM_U));
        } else if (schetSumUlist.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_MUST_NOT_BE_EMPTY, Tag.SCHET + "." + Tag.SUM_U));
        }
        return error.toString();

    }

    public static String verifyZap(String xmlFileTitlePrefix, NodeList zapList) {
        StringBuilder error = new StringBuilder("");
        String nZap = "0";
        for (int i = 0; i < zapList.getLength(); i++) {
            Element zap = (Element) zapList.item(i);
            //Проверить наличие подэлемента N_ZAP
            NodeList nZapList = zap.getElementsByTagName(Tag.N_ZAP.toString());
            if (nZapList.getLength() == 0) {
                error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP, Tag.N_ZAP, (Integer.parseInt(nZap) + 1)));
            } else if (nZapList.item(0).getTextContent().equals("")) {
                error.append(String.format(SUBELEMENT_VALUE_IN_ZAP_MUST_NOT_BE_EMPTY, Tag.N_ZAP, (Integer.parseInt(nZap) + 1)));
            } else {
                nZap = nZapList.item(0).getTextContent();
                error.append(verifyPacientZsl(xmlFileTitlePrefix, zap, nZap));
            }
        }
        return error.toString();
    }

    public static String verifyPacientZsl(String xmlFileTitlePrefix, Element zap, String nZap) {
        StringBuilder error = new StringBuilder("");
        //Проверить наличие подэлемента PACIENT
        NodeList patientList = zap.getElementsByTagName(Tag.PACIENT.toString());
        if (patientList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP, Tag.PACIENT, nZap));
        } else {
            NodeList patientIdPacList = ((Element) patientList.item(0)).getElementsByTagName(Tag.ID_PAC.toString());
            if (patientIdPacList.getLength() == 0) {
                error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP, Tag.PACIENT + "." + Tag.ID_PAC, nZap));
            } else if (patientIdPacList.item(0).getTextContent().equals("")) {
                error.append(String.format(SUBELEMENT_VALUE_IN_ZAP_MUST_NOT_BE_EMPTY, Tag.PACIENT + "." + Tag.ID_PAC, nZap));
            }
            if (Main.getInvoiceType().equals(Main.Type.DISP))
                error.append(XmlVerificationDisp.verifyPacientNpolisList(patientList, nZap));
        }
        //Проверить наличие подэлемента Z_SL
        NodeList zSlList = zap.getElementsByTagName(Tag.Z_SL.toString());
        if (zSlList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP, Tag.Z_SL, nZap));
        } else {
            Main.Type invoiceType = Main.getInvoiceType();
            error.append(invoiceType.equals(Main.Type.OSN_ONKO_INOGOR) ? XmlVerificationOsn.verifyZsl(xmlFileTitlePrefix, (Element) zSlList.item(0), nZap) :
                    invoiceType.equals(Main.Type.DISP) ? XmlVerificationDisp.verifyZsl((Element) zSlList.item(0), nZap) :
                            XmlVerificationVmp.verifyZsl((Element) zSlList.item(0), nZap));
        }
        return error.toString();
    }

}
