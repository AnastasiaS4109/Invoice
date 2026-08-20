package com.invoice.vmp;

import com.invoice.main.enumeration.Tag;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class XmlVerificationVmp {
    private static final String THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE = "Отсутствует подэлемент %s в элементе " + Tag.ZAP + " %s " + Tag.IDCASE + " %s\n";
    private static final String SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY = "Значение подэлемента %s в элементе " + Tag.ZAP + " %s " + Tag.IDCASE + " %s не должно быть пустым\n";

    public static String verifyZsl(Element zSlElement, String nZap) {
        StringBuilder error = new StringBuilder("");
        //Проверить наличие подэлемента Z_SL.IDCASE
        String idCase = "*";
        NodeList zSlIdCaseList = zSlElement.getElementsByTagName(Tag.IDCASE.toString());
        if (zSlIdCaseList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE + " " + Tag.ZAP + " " + nZap, Tag.Z_SL + "." + Tag.IDCASE, nZap, idCase));
        } else if (zSlIdCaseList.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY + " " + Tag.ZAP + " " + nZap, Tag.Z_SL + "." + Tag.IDCASE, nZap, idCase));
        } else {
            idCase = zSlIdCaseList.item(0).getTextContent();
        }

        //Проверить наличие подэлемента Z_SL.KD_Z
        NodeList zSlKdZList = zSlElement.getElementsByTagName(Tag.KD_Z.toString());
        if (zSlKdZList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.KD_Z, nZap, idCase));
        } else if (zSlKdZList.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.KD_Z, nZap, idCase));
        }

        //Проверить наличие подэлемента Z_SL.SL
        NodeList zSlSlList = zSlElement.getElementsByTagName(Tag.SL.toString());
        if (zSlSlList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL, nZap, idCase));
        } else {
            Element zSlSlElement = (Element) zSlSlList.item(0);
            if (!idCase.equals(""))
                error.append(verifyZslSl(zSlSlElement, nZap, idCase));
        }

        return error.toString();
    }

    public static String verifyZslSl(Element zSlSlElement, String nZap, String idCase) {
        StringBuilder error = new StringBuilder("");
        //Проверить подэлемент Z_SL.SL.CODE_MES1
        NodeList zSlSlCodeMes1List = zSlSlElement.getElementsByTagName(Tag.CODE_MES1.toString());
        if (zSlSlCodeMes1List.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.CODE_MES1, nZap, idCase));
        } else if (zSlSlCodeMes1List.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.CODE_MES1, nZap, idCase));
        }

        //Проверить подэлемент Z_SL.SL.PODR
        NodeList zSlSlPodrList = zSlSlElement.getElementsByTagName(Tag.PODR.toString());
        if (zSlSlPodrList.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.PODR, nZap, idCase));
        } else if (zSlSlPodrList.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.PODR, nZap, idCase));
        }

        //Проверить подэлемент Z_SL.SL.SUM_M
        NodeList zSlSlSumMlist = zSlSlElement.getElementsByTagName(Tag.SUM_M.toString());
        if (zSlSlSumMlist.getLength() == 0) {
            error.append(String.format(THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.SUM_M, nZap, idCase));
        } else if (zSlSlSumMlist.item(0).getTextContent().equals("")) {
            error.append(String.format(SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.SUM_M, nZap, idCase));
        }

        return error.toString();
    }
}
