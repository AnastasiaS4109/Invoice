package com.invoice.osn_onko_inogorod.enumeration;

public enum StructuralUnit {
    FILIAL("ФИЛИАЛ: "),CLINIC_ADULTS("Поликлиника. Взрослые. "),CLINIC("Поликлиника. "),
    CLINIC_CHILDREN( "Поликлиника. Дети. "), HOSPITAL("Стационар. "),
    HOSPITAL_ADULTS("Круглосуточный стационар. Взрослые. "),
    HOSPITAL_CHILDREN( "Круглосуточный стационар. Дети. "),
    DAY_HOSPITAL_BY_HOSPITAL_ADULTS("Дневной стационар при стационаре. Взрослые. "),
    DAY_HOSPITAL_BY_HOSPITAL_CHILDREN( "Дневной стационар при стационаре. Дети. "),
    DAY_HOSPITAL_BY_CLINIC_ADULTS("Дневной стационар при поликлинике. Взрослые. "),
    DAY_HOSPITAL_BY_CLINIC_CHILDREN( "Дневной стационар при поликлинике. Дети. "),
    STOMATOLOGY("Стоматология"),
    AIDS_CENTER("СПИД-центр. ");

    private String name;

    StructuralUnit(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
