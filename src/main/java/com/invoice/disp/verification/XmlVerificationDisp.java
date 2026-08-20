package com.invoice.disp.verification;

import com.invoice.main.enumeration.Tag;
import com.invoice.main.message.Xml;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class XmlVerificationDisp {
    public static StringBuilder verifyPacientNpolisList(NodeList patientList, String nZap) {
        StringBuilder error = new StringBuilder("");
        NodeList patientNpolisList = ((Element) patientList.item(0)).getElementsByTagName(Tag.NPOLIS.toString());
        if (patientNpolisList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP, Tag.PACIENT + "." + Tag.NPOLIS, nZap));
        } else if (patientNpolisList.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_MUST_NOT_BE_EMPTY, Tag.PACIENT + "." + Tag.NPOLIS, nZap));
        }
        return error;
    }

    public static String verifyZsl(Element zSlElement, String nZap) {
        //Проверить наличие подэлемента Z_SL.IDCASE
        StringBuilder error = new StringBuilder("");
        NodeList zSlIdCase = zSlElement.getElementsByTagName(Tag.IDCASE.toString());
        String idCase = "*";
        if (zSlIdCase.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.IDCASE, nZap,idCase));
        } else if (zSlIdCase.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.IDCASE, nZap,idCase));
        } else {
            idCase = zSlElement.getElementsByTagName(Tag.IDCASE.toString()).item(0).getTextContent();
        }

        //Проверить наличие подэлемента Z_SL.SL
        NodeList zSlSlList = zSlElement.getElementsByTagName(Tag.SL.toString());
        if (zSlSlList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL, nZap, idCase));
        } else {
            error.append(verifyZslSlList((Element) zSlSlList.item(0), nZap, idCase));
        }
        return error.toString();
    }

    public static String verifyZslSlList(Element zSlSlElement, String nZap, String idCase) {
        StringBuilder error = new StringBuilder("");
        //Проверить подэлемент Z_SL.SL.SL_ID
        NodeList zSlSlSlIdList = zSlSlElement.getElementsByTagName(Tag.SL_ID.toString());
        if (zSlSlSlIdList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.SL_ID, nZap, idCase));
        } else if (zSlSlSlIdList.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.SL_ID, nZap, idCase));
        }
        //Проверить наличие подэлемента Z_SL.SL.DS1
        NodeList zSlSlDs1List = zSlSlElement.getElementsByTagName(Tag.DS1.toString());
        if (zSlSlDs1List.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.DS1, nZap, idCase));
        } else if (zSlSlDs1List.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.DS1, nZap, idCase));
        }

        //Проверить наличие подэлемента Z_SL.SL.SUM_M
        NodeList zSlSlSumMList = zSlSlElement.getElementsByTagName(Tag.SUM_M.toString());
        if (zSlSlSumMList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.SUM_M, nZap, idCase));
        } else if (zSlSlSumMList.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.SUM_M, nZap, idCase));
        }
        //Проверить подэлемент Z_SL.SL.USL
        NodeList zSlSlUslList = zSlSlElement.getElementsByTagName(Tag.USL.toString());
        if (zSlSlUslList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL, nZap, idCase));
        } else {
            error.append(verifyUsl(zSlSlUslList, nZap, idCase));
        }
        return error.toString();
    }

    public static String verifyUsl(NodeList zSlSlUslList, String nZap, String idCase) {
        StringBuilder error = new StringBuilder("");
        for (int i = 0; i < zSlSlUslList.getLength(); i++) {
            Node zSlSlUsl = zSlSlUslList.item(i);
            String RTY = "*";
            //Проверить наличие подэлемента Z_SL.SL.USL.RTY
            NodeList zSlSlUslRTY = ((Element) zSlSlUsl).getElementsByTagName(Tag.RTY.toString());
            if (zSlSlUslRTY.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.RTY, nZap, idCase, RTY));
            } else if (zSlSlUslRTY.item(0).getTextContent().isEmpty()) {
                error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.RTY, nZap, idCase, RTY));
            } else {
                RTY = ((Element) zSlSlUsl).getElementsByTagName(Tag.RTY.toString()).item(0).getTextContent();
            }
            //Проверить наличие подэлемента Z_SL.SL.USL.LPU_1
            NodeList zSlSlUslLpu1 = ((Element) zSlSlUsl).getElementsByTagName(Tag.LPU_1.toString());
            if (zSlSlUslLpu1.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.LPU_1, nZap, idCase, RTY));
            } else if (zSlSlUslLpu1.item(0).getTextContent().isEmpty()) {
                error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.LPU_1, nZap, idCase, RTY));
            }
            //Проверить наличие подэлемента Z_SL.SL.USL.NM_Y
            NodeList zSlSlUslnmy = ((Element) zSlSlUsl).getElementsByTagName(Tag.NM_Y.toString());
            if (zSlSlUslnmy.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.NM_Y, nZap, idCase, RTY));
            } else if (zSlSlUslnmy.item(0).getTextContent().isEmpty()) {
                error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.NM_Y, nZap, idCase, RTY));
            }
            //Проверить наличие подэлемента Z_SL.SL.USL.TARIF
            NodeList zSlSlUslTarif = ((Element) zSlSlUsl).getElementsByTagName(Tag.TARIF.toString());
            if (zSlSlUslTarif.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.TARIF, nZap, idCase, RTY));
            } else if (zSlSlUslTarif.item(0).getTextContent().isEmpty()) {
                error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.TARIF, nZap, idCase, RTY));
            }
            //Проверить наличие подэлемента Z_SL.SL.USL.SUMV_USL
            NodeList zSlSlUslSumvUsl = ((Element) zSlSlUsl).getElementsByTagName(Tag.SUMV_USL.toString());
            if (zSlSlUslSumvUsl.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.SUMV_USL, nZap, idCase, RTY));
            } else if (zSlSlUslSumvUsl.item(0).getTextContent().isEmpty()) {
                error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.SUMV_USL, nZap, idCase, RTY));
            }
            //Проверить наличие подэлемента Z_SL.SL.USL.DATE_OUT
            NodeList zSlSlUslDateOut = ((Element) zSlSlUsl).getElementsByTagName(Tag.DATE_OUT.toString());
            if (zSlSlUslDateOut.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.DATE_OUT, nZap, idCase, RTY));
            } else if (zSlSlUslDateOut.item(0).getTextContent().isEmpty()) {
                error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.DATE_OUT, nZap, idCase, RTY));
            }
        }
        return error.toString();
    }

}
