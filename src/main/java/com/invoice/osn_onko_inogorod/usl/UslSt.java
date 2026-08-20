package com.invoice.osn_onko_inogorod.usl;

public class UslSt extends Usl {
    private String nKsg;
    private String lpu_1;
    private String ds1;
    private int kd;

    public UslSt(String idPac, String idCase, String lpu_1, int slId, String otd, String nameOtd, String idsp, double sum, String nKsg, String forPom, String ds1, int kd) {
        super(idPac, idCase, slId, otd, nameOtd, forPom, idsp, sum);
        this.lpu_1 = lpu_1;
        this.nKsg = nKsg;
        this.ds1 = ds1;
        this.kd = kd;
    }
    public void setNksg(String nKsg) {
        this.nKsg = nKsg;
    }
    public String getNksg() {
        return nKsg;
    }

    public void setLpu1(String lpu1) {
        this.lpu_1 = lpu1;
    }

    public String getLpu1() {
        return lpu_1;
    }
    public void setKd(int kd) {
        this.kd = kd;
    }
    public int getKd() {
        return kd;
    }
    public void setDs1(String ds1) {
        this.ds1 = ds1;
    }
    public String getDs1() {
        return ds1;
    }

    public String toString() {
        return super.toString() + " " + nKsg + " " + kd + " " + ds1;
    }
}
