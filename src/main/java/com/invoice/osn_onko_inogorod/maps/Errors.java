package com.invoice.osn_onko_inogorod.maps;

public enum Errors {
    GROUPING_USL_BY_NM_Y_PODR_LPU_1("Услуга RTY %s IDCASE %s не соответствует критериям разделения услуг." +
            " Необходимо проверить NM_Y, PODR, LPU_1 услуги\n"),
    GROUPING_KSG_BY_N_KSG_PODR("Услуга N_KSG %s IDCASE %s не соответствует критериям разделения услуг. Необходимо проверить N_KSG, PODR услуги\n"),
    USL_LPU1_ERROR("Ошибка чтения LPU_1 %s по услуге USL c RTY %s IDCASE %s по справочнику T010. Сообщите о проблеме разработчику\n"),
    KSG_KPG_LPU1_ERROR("Ошибка чтения LPU_1 %s по услуге KSG_KPG c N_KSG %s IDCASE %s по справочнику T010. Сообщите о проблеме разработчику");
    private String text;

    Errors(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
