package com.invoice.main.enumeration;

public enum XmlPrefix {
    HM("HM"),
    CM("CM"),
    RM("RM"),
    CR("CR"),

    TM("TM"),
    TR("TR"),
    DA("DA"),
    DB("DB"),
    DF("DF"),
    DO("DO"),
    DP("DP"),
    DV("DV"),
    DS("DS"),
    DU("DU"),
    LA("LA"),
    LB("LB"),
    LF("LF"),
    LO("LO"),
    LP("LP"),
    LV("LV"),
    LS("LS"),
    LU("LU");
    private String name;

    XmlPrefix(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean equals(XmlPrefix regPrefix) {
        return this.getName().equals(regPrefix.getName());
    }
}
