package com.invoice.osn_onko_inogorod.usl;

public class Usl {
    private String idPac;
    private String idCase;
    private int slId;
    private String lpu_1;
    private String otd;
    private String nameOtd;
    private String forPom;
    private String idsp;
    private double sum;

    public Usl(String idPac, String idCase, int slId, String otd, String nameOtd, String forPom, String idsp, double sum) {
        this.idPac = idPac;
        this.idCase = idCase;
        this.slId = slId;
        this.otd = otd;
        this.nameOtd = nameOtd;
        this.forPom = forPom;
        this.idsp = idsp;
        this.sum = sum;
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

    public void setSlId(int slId) {
        this.slId = slId;
    }

    public int getSlId() {
        return slId;
    }


    public void setOtd(String otd) {
        this.otd= otd;
    }

    public String getOtd() {
        return otd;
    }

    public void setLpu1(String lpu1) {
        this.lpu_1 = lpu1;
    }

    public String getLpu1() {
        return lpu_1;
    }

    public void setNameOtd(String nameOtd) {
        this.nameOtd = nameOtd;
    }

    public String getNameOtd() {
        return nameOtd;
    }

    public void setForPom(String forPom) {
        this.forPom = forPom;
    }

    public String getForPom() {
        return forPom;
    }

    public void setIdsp(String idsp) {
        this.idsp = idsp;
    }

    public String getIdsp() {
        return idsp;
    }

    public void setSum(double sum) {
        this.sum = sum;
    }

    public double getSum() {
        return sum;
    }

    public String toString() {
        return idPac + " " + slId + " " + otd + " " + lpu_1 + " " + nameOtd + " " + forPom + " " + sum;
    }
}

