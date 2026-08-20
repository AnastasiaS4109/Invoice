package com.invoice.disp.types;


public enum DispType {
    PROFOUND_DISP_FIRST_STAGE_DA("Углубленная диспансеризация 1 этап DA"),
    PROFOUND_DISP_SECOND_STAGE_DB("Углубленная диспансеризация 2 этап DB"),
    PERIODIC_SCREENING_CHILDREN_DF("Профилактические осмотры детского населения DF"),
    PERIODIC_SCREENING_ADULTS_DO("Профилактические осмотры взрослого населения DO"),
    DISP_FIRST_STAGE_DP("Диспансеризация 1 этап DP"),
    DISP_SECOND_STAGE_DV("Диспансеризация 2 этап DV"),
    DISP_ORPHAN_CHILDREN_IN_HOSPITAL_DS("Диспансеризация детей-сирот в стационаре DS"),
    DISP_ORPHAN_CHILDREN_IN_FAMILIES_DU("Диспансеризация детей-сирот в семьях DU");
    private String name;

    DispType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }


}
