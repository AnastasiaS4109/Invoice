package com.invoice.main.message;

import com.invoice.main.design.FxDesign;

public class Java {
    private static final String CHOOSE_XML_FILE_MESSAGE = "Выберите .xml file";
    private static final String CHOOSE_FILES_MESSAGE = "Выберите файлы %s*.xml и %s*.xml";
    private static final String XML = ".xml";
    private static final String FILE_HAS_NOT_BEEN_CHOSEN_MESSAGE = "Файл не выбран";
    private static final String FILES_HAVE_NOT_BEEN_CHOSEN_MESSAGE = "Файлы не выбраны";
    private static final String TWO_FILES_MUST_BE_CHOSEN_MESSAGE = "Должны быть выбраны 2 файла %s*.xml и %s*.xml";
    private static final String NOT_XML_FILE_HAS_BEEN_CHOSEN_MESSAGE = "Выбран файл не формата .xml";
    private static final String WRONG_FILE_HAS_BEEN_CHOSEN_MESSAGE = "Неверно выбран файл .xml. Выберите файл .xml, начинающийся c ";
    private static final String CREATE_INVOICE_TEXT = "Создать новый счет .xls";
    private static final String WAIT_MESSAGE = "Подождите 2-5 мин...";
    private static final String MISTAKES = "ОШИБКИ!";
    private static final String READY_MESSAGE = "Готово!";
    private static final String OUTPUT_FILE_IS_IN_FOLDER_MESSAGE = "\nФайл %s находится в папке " + "'" + FxDesign.getOutputFolder() + "'";


    public static String getChooseFilesText() {
        return CHOOSE_FILES_MESSAGE;
    }

    public static String getXml() {
        return XML;
    }

    public static String getChooseXmlFileText() {
        return CHOOSE_XML_FILE_MESSAGE;
    }

    public static String getFileHasNotBeenChosenMessage() {
        return FILE_HAS_NOT_BEEN_CHOSEN_MESSAGE;
    }

    public static String getFilesHaveNotBeenChosenMessage() {
        return FILES_HAVE_NOT_BEEN_CHOSEN_MESSAGE;
    }

    public static String getTwoFilesMustBeChosenMessage() {
        return TWO_FILES_MUST_BE_CHOSEN_MESSAGE;
    }

    public static String getInvoiceCreationText() {
        return CREATE_INVOICE_TEXT;
    }

    public static String getWaitMessage() {
        return WAIT_MESSAGE;
    }

    public static String getReadyMessage() {
        return READY_MESSAGE;
    }

    public static String getMistakes() {
        return MISTAKES;
    }

    public static String getOutputFileLocationMessage() {
        return OUTPUT_FILE_IS_IN_FOLDER_MESSAGE;
    }

    public static String getNotXmlFileHasBeenChosenMessage() {
        return NOT_XML_FILE_HAS_BEEN_CHOSEN_MESSAGE;
    }

    public static String getWrongFileHasBeenChosenMessage() {
        return WRONG_FILE_HAS_BEEN_CHOSEN_MESSAGE;
    }
}
