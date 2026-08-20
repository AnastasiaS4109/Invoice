package com.invoice.osn_onko_inogorod.enumeration;

public enum Department {
    CLINIC_VISITING("Поликлиника (посещения, обращения)"),
    CLINIC_URGENT("Поликлиника (неотложная помощь)"),
    CLINIC_CONSULTING("Поликлиника (консультатив.)"),
    HOSPITAL("Стационар"),
    DAY_HOSPITAL_BY_HOSPITAL("Дневной стационар при стационаре"),
    DAY_HOSPITAL_BY_CLINIC("Дневной стационар при полик"),
    AMBULANCE("Скорая"),
    STOMATOLOGY("Стоматология"),
    FAPS("ФАПы"),
    DIAGNOSTICS("Диагностические услуги"),
    ADDITIONAL_SUM("Дополнительная сумма"),
    DISPENSARY_OBSERVATION("Диспансерное наблюдение");
    private String name;

    Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean equals(Department department) {
        return this.getName().equals(department.getName());
    }
}
