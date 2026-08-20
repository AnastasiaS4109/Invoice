package com.invoice.main.design;

public class FxDesign {
    private static final String OUTPUT_FOLDER = "C:\\Users\\User\\Downloads\\";
    private static final String FONT_SIZE_12 = "-fx-font-size: 12;";
    private static final String FONT_ARIAL = "-fx-font-family: Arial;";
    private static final String FONT_COLOR_RED = "-fx-text-fill: rgb(153, 0, 0)";
    private static final String LOGIN_LABEL_TEXT = "Логин";
    private static final String PASSWORD_LABEL_TEXT = "Пароль";
    private static final String NOTE_LABEL_TEXT = "Нажмите на клавишу 'Enter' после заполнения полей";
    private static final String LABEL_ID = "labelSteps";
    private static final String MSG_LABEL_ID = "message";
    private static final String HBOX_ID = "hbox";
    private static final String VBOX_ID = "vbox";
    private static final String VBX_ID = "vbx";
    private static final int VBOX_WIDTH = 250;
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 500;
    private static final String BUTTON_WIDTH = "-fx-min-width: 400;-fx-max-width: 400;-fx-pref-width: 400;";
    private static final String CSS = "/css/FxDesign.css";
    private static final String RETURN_TO_START = "Вернуться к старту";

    public static String getOutputFolder() {
        return OUTPUT_FOLDER;
    }

    public static String getFontSize12() {
        return FONT_SIZE_12;
    }

    public static String getFontArial() {
        return FONT_ARIAL;
    }

    public static String getFontColorRed() {
        return FONT_COLOR_RED;
    }

    public static String getLoginLabelText() {
        return LOGIN_LABEL_TEXT;
    }

    public static String getPasswordLabelText() {
        return PASSWORD_LABEL_TEXT;
    }

    public static String getNoteLabelText() {
        return NOTE_LABEL_TEXT;
    }

    public static String getLabelId() {
        return LABEL_ID;
    }

    public static String getMsgLabelId() {
        return MSG_LABEL_ID;
    }

    public static String getHboxId() {
        return HBOX_ID;
    }

    public static String getVboxId() {
        return VBOX_ID;
    }

    public static String getVbxId() {
        return VBX_ID;
    }

    public static int getWidth() {
        return WIDTH;
    }

    public static int getVboxWidth() {
        return VBOX_WIDTH;
    }

    public static int getHeight() {
        return HEIGHT;
    }

    public static String getButtonWidth() {
        return BUTTON_WIDTH;
    }

    public static String getCss() {
        return CSS;
    }

    public static String getReturnToStart() {
        return RETURN_TO_START;
    }

}

