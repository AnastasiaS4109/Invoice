package com.invoice.main.message;

public class Xls {
    static final String XML = "xml";
    private static final String INVOICE = "Счет-фактура";
    private static final String RU = "ru";
    private static final String SUMM_RUR = "Сумма(руб)";
    private static final String SUMM_RUR_TOTAL = "Сумма(руб)" + ": ";
    private static final String MEDICAL_ORGANIZATION = "Медицинское учреждение";
    private static final String INVOICE_NR = "СЧЕТ-ФАКТУРА №";
    private static final String FROM = " от ";
    private static final String FOR_RENDERED_MEDICAL_SERVICES_FOR_LOCAL_PATIENTS_FOR_TIMEPERIOD = "За оказанные медицинские услуги пациентам своей территории за ";
    private static final String TOTAL_SUM = "Итого (сумма общая), руб";
    private static String MAIN_DOCTOR = "";
    private static String CHIEF_ACCOUNTANT = "Гл.бухгалтер";
    private static String LOCUS_SIGILLI = "М.П";
    private static final String PATIENTS_QUANTITY = "Кол-во пациентов:";
    private static final String PATIENTS_QUANTITY_TOTAL = "Кол-во пациентов ИТОГО:";
    private static final String DUPLICATES_QUANTITY = "Кол-во пациентов, в течение  месяца\n\r" +
            " обсл. в основной МО и филиалах:";
    private static final String DUPLICATES_QUANTITY_TOTAL = "Кол-во пациентов, в течение  месяца\n\r" +
            " обсл. в основной МО и филиалах ИТОГО:";
    private static final String CASES_QUANTITY = "Кол-во случаев";
    private static final String CASES_QUANTITY_TOTAL = "Кол-во случаев ИТОГО:";
    private static final String USL_QUANTITY = "Кол-во услуг";
    private static final String USL_QUANTITY_TOTAL = "Кол-во услуг ИТОГО:";
    private static final String OPERATIONS_QUANTITY_TOTAL = "Кол-во операций ИТОГО:";
    private static final String KSG_KPG_QUANTITY_TOTAL = "Кол-во случаев по КСГ/КПГ ИТОГО:";
    private static final String KOIKO_DAYS = "Койко-дни";
    private static final String USL_CODE = "Код услуги";
    private static final String USL_NAME = "Наименование услуги";
    private static final String TARIF = "Тариф";
    private static final String TOTAL_IN_DEPARTMENT = "Итого по отделению: ";
    private static final String TOTAL_IN_FAP = "Итого по ФАПу: ";
    private static final String UET = "УЕТ";
    private static final String PLAN_AID = "Плановая помощь";
    private static final String URGENT_AID = "Неотложная помощь";
    private static final String EMERGENCY_AID = "Экстренная помощь";
    private static final String TOTAL = "Итого";
    private static final String DEPARTMENT = "Отделение: ";
    private static final String INVOICE_ = "счет-фактура_";
    private static final String XLS = ".xls";
    private static final String DUPLICATES = "Дубликаты";


    public static String getInvoice() {
        return INVOICE;
    }
    public static String getRU() {
        return RU;
    }
    public static String getSummRUR() {
        return SUMM_RUR;
    }

    public static String getSummRURTotal() {
        return SUMM_RUR_TOTAL;
    }

    public static String getMedicalOrganization() {
        return MEDICAL_ORGANIZATION;
    }

    public static String getInvoiceNr() {
        return INVOICE_NR;
    }

    public static String getFrom() {
        return FROM;
    }

    public static String getForRenderedMedicalServicesForLocalPatientsForTimeperiod() {
        return FOR_RENDERED_MEDICAL_SERVICES_FOR_LOCAL_PATIENTS_FOR_TIMEPERIOD;
    }

    public static String getTotalSumHeading() {
        return TOTAL_SUM;
    }

    public static void setMainDoctorHeading(String codeMo) {
        if (codeMo.equals("600033"))
            MAIN_DOCTOR = "И.о. главного врача";
        else
            MAIN_DOCTOR = "Главный врач";
    }


    public static String getMainDoctorHeading() {
        return MAIN_DOCTOR;
    }

    public static void setChiefAccountantHeading(String codeMo) {
        if (codeMo.equals("600033"))
            CHIEF_ACCOUNTANT = "Гл. бухгалтер";
        else
            CHIEF_ACCOUNTANT = "Гл. бухгалтер";
    }

    public static String getChiefAccountantHeading() {
        return CHIEF_ACCOUNTANT;
    }

    public static void setLocusSigilli(String codeMo) {
        if (codeMo.equals("600033"))
            LOCUS_SIGILLI = "М.П.";
        else
            LOCUS_SIGILLI = "";
    }

    public static String getLocusSigilli() {
        return LOCUS_SIGILLI;
    }

    public static String getPatientsQuantityHeading() {
        return PATIENTS_QUANTITY;
    }

    public static String getPatientsQuantityTotalHeading() {
        return PATIENTS_QUANTITY_TOTAL;
    }

    public static String getDuplicatesQuantityHeading() {
        return DUPLICATES_QUANTITY;
    }

    public static String getDuplicatesQuantityTotalHeading() {
        return DUPLICATES_QUANTITY_TOTAL;
    }

    public static String getCasesQuantityHeading() {
        return CASES_QUANTITY;
    }

    public static String getCasesQuantityTotalHeading() {
        return CASES_QUANTITY_TOTAL;
    }

    public static String getUslQuantityHeading() {
        return USL_QUANTITY;
    }

    public static String getUslQuantityTotalHeading() {
        return USL_QUANTITY_TOTAL;
    }

    public static String getOperationsQuantityTotalHeading() {
        return OPERATIONS_QUANTITY_TOTAL;
    }

    public static String getKsgKpgQuantityTotal() {
        return KSG_KPG_QUANTITY_TOTAL;
    }

    public static String getUslCodeHeading() {
        return USL_CODE;
    }

    public static String getKoikoDaysHeading() {
        return KOIKO_DAYS;
    }

    public static String getUslNameHeading() {
        return USL_NAME;
    }

    public static String getTarifHeading() {
        return TARIF;
    }

    public static String getTotalInDepartmentHeading() {
        return TOTAL_IN_DEPARTMENT;
    }

    public static String getTotalInFapHeading() {
        return TOTAL_IN_FAP;
    }

    public static String getUetHeading() {
        return UET;
    }

    public static String getPlanAidHeading() {
        return PLAN_AID;
    }

    public static String getUrgentAidHeading() {
        return URGENT_AID;
    }

    public static String getEmergencyAidHeading() {
        return EMERGENCY_AID;
    }

    public static String getTotal() {
        return TOTAL;
    }

    public static String getDepartmentHeading() {
        return DEPARTMENT;
    }

    public static String getInvoice_() {
        return INVOICE_;
    }

    public static String getXls() {
        return XLS;
    }

    public static String getDuplicates() {
        return DUPLICATES;
    }

    public static String getXml() {
        return XML;
    }



}
