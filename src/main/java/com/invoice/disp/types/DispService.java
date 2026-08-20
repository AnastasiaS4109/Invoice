package com.invoice.disp.types;

public enum DispService {
    THERAPIST_EPICRISIS("Заключение врача"), PEDIATRIST_INSPECTION("Осмотр педиатра"), COMPLEX_VISITING("Комплексное посещение"),
    DISP_ORPHAN_CHILDREN("Диспансеризация детей-сирот");
    private String name;

    DispService(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }


}


