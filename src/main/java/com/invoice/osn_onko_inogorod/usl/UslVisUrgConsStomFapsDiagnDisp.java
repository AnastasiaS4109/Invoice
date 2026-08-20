package com.invoice.osn_onko_inogorod.usl;

public class UslVisUrgConsStomFapsDiagnDisp extends Usl {
    private String RTY;
    private String lpu_1;
    private String pCel;
    private String nmy;
    private String nameUsl;
    private double kolUsl;
    private double tarif;
    private double uetPerUnit ;

    public UslVisUrgConsStomFapsDiagnDisp(String idPac, String idCase, String lpu_1, int slId, String pCel, String otd, String nameOtd, String idsp, double sum, String RTY, String nmy,
                                      String nameUsl, double kolUsl, double tarif, String forPom, double uetPerUnit) {
        super(idPac, idCase, slId, otd, nameOtd, forPom, idsp, sum);
        this.RTY = RTY;
        this.lpu_1 = lpu_1;
        this.pCel = pCel;
        this.nmy = nmy;
        this.nameUsl = nameUsl;
        this.kolUsl = kolUsl;
        this.tarif = tarif;
        this.uetPerUnit = uetPerUnit;
    }

    public void setRTY(String RTY) {
        this.RTY = RTY;
    }

    public String getRTY() {
        return RTY;
    }

    public void setLpu1(String lpu1) {
        this.lpu_1 = lpu1;
    }

    public String getLpu1() {
        return lpu_1;
    }

    public void setPcel(String pCel) {
        this.pCel = pCel;
    }

    public String getPcel() {
        return pCel;
    }


    public void setnmy(String nmy) {
        this.nmy = nmy;
    }

    public String getnmy() {
        return nmy;
    }

    public void setNameUsl(String nameUsl) {
        this.nameUsl = nameUsl;
    }

    public String getNameUsl() {
        return nameUsl;
    }

    public void setKolUsl(double kolUsl) {
        this.kolUsl = kolUsl;
    }

    public double getKolUsl() {
        return kolUsl;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }

    public double getTarif() {
        return tarif;
    }

    public void setUetPerUnit(double uetPerUnit) {
        this.uetPerUnit = uetPerUnit;
    }

    public double getUetPerUnit() {
        return uetPerUnit;
    }


    public String toString() {
        return super.toString() + " " + nmy + " " + nameUsl + " " + kolUsl + " " + tarif + " " + uetPerUnit;
    }
}
