package com.invoice.vmp;

public class UslVmp {
    private String idPac;
    private String idCase;
    private String structuralUnit;
    private String lpu1;
    private String otd;
    private String codeKsg;
    private int kdZ;
    private double sumM;

    public UslVmp(String idPac, String idCase, String structuralUnit, String lpu1, String otd, String codeKsg, int kdZ, double sumM) {
        this.idPac = idPac;
        this.idCase = idCase;
        this.structuralUnit = structuralUnit;
        this.lpu1 = lpu1;
        this.otd = otd;
        this.codeKsg = codeKsg;
        this.kdZ = kdZ;
        this.sumM = sumM;
    }

    public void setIdPac(String idPac) {
        this.idPac = idPac;
    }

    public String getIdPac() {
        return idPac;
    }

    public void setIdCase(String idCase) {
        this.idCase = idCase;
    }

    public String getIdCase() {
        return idCase;
    }


    public void setStructuralUnit(String structuralUnit) {
        this.structuralUnit = structuralUnit;
    }

    public String getStructuralUnit() {
        return structuralUnit;
    }

    public void setLpu1(String lpu1) {
        this.lpu1 = lpu1;
    }

    public String getLpu1() {
        return lpu1;
    }


    public void setOtd(String otd) {
        this.otd = otd;
    }

    public String getOtd() {
        return otd;
    }

    public void setICodeKsg(String codeKsg) {
        this.codeKsg = codeKsg;
    }

    public String getCodeKsg() {
        return codeKsg;
    }

    public void setKdZ(int kdZ) {
        this.kdZ = kdZ;
    }

    public int getKdZ() {
        return kdZ;
    }

    public void setSumM(double sumM) {
        this.sumM = sumM;
    }

    public double getSumM() {
        return sumM;
    }


    public String toString() {
        return codeKsg + " " + kdZ + " " + sumM;
    }
}

