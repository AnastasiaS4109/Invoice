package com.invoice.main.message;

import com.invoice.main.enumeration.Tag;

public class Xml {
    public static final String THERE_IS_NO_SUBELEMENT_IN_ZAP = "Отсутствует подэлемент %s в элементе "  + Tag.ZAP + " %s в xml\n";
    public static final String SUBELEMENT_VALUE_IN_ZAP_MUST_NOT_BE_EMPTY = "Значение подэлемента %s в элементе " + Tag.ZAP + " %s в xml не должно быть пустым\n";
    public static final String SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY = "Значение подэлемента %s в элементе %s в услуге " + Tag.USL + " " + Tag.RTY + " %s в xml не должно быть пустым\n";
    public static final String THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE = "Отсутствует подэлемент %s в элементе " + Tag.ZAP + " %s " + Tag.IDCASE + " %s в xml\n";
    public static final String SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY = "Значение подэлемента %s в элементе " + Tag.ZAP + " %s " + Tag.IDCASE + " %s в xml не должно быть пустым\n";
    public static final String THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL = "Отсутствует подэлемент %s в элементе " + Tag.ZAP + " %s " + Tag.IDCASE + " %s в услуге " + Tag.USL + " " + Tag.RTY + " %s in xml\n";
    public static final String THERE_IS_NO_SUBELEMENT_IN_ZAP_IN_KSG_KPG = "Отсутствует подэлемент %s в элементе " + Tag.ZAP + " %s " + Tag.IDCASE + " %s в услуге " + Tag.KSG_KPG + " " + Tag.N_KSG + " %s in xml\n";
    public static final String SUBELEMENT_VALUE_IN_ZAP_IN_KSG_KPG_MUST_NOT_BE_EMPTY = "Значение подэлемента %s в элементе " + Tag.ZAP + " %s " + Tag.IDCASE + " %s в услуге " + Tag.KSG_KPG + " " + Tag.N_KSG + " %s в xml не должно быть пустым\n";

}
