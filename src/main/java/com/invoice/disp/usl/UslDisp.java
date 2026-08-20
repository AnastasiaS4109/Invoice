package com.invoice.disp.usl;

import com.invoice.disp.types.DispService;
import java.time.LocalDate;

public class UslDisp {
    private String idCase;
    private String idPac;
    private String nPolis;
    private String ds1;
    private LocalDate ld;
    private int slId;
    private String lpu1;
    private String otd;
    private String RTY;
    private String nmy;
    private String nameUsl;
    private double tarif;
    private double sumM;
    private String sumVusl;
    private String comentu;
    private static DispService dispService;

    public UslDisp(String idCase, String idPac, String nPolis, String ds1, LocalDate ld, int slId,
                   String lpu1, String otd, String RTY, String nmy, String nameUsl, double tarif,
                   double sumM, String comentu, String sumVusl) {
        this.idCase = idCase;
        this.idPac = idPac;
        this.nPolis = nPolis;
        this.ds1 = ds1;
        this.ld = ld;
        this.slId = slId;
        this.lpu1 = lpu1;
        this.otd = otd;
        this.RTY = RTY;
        this.nmy = nmy;
        this.nameUsl = nameUsl;
        this.tarif = tarif;
        this.sumM = sumM;
        this.comentu = comentu;
        this.sumVusl = sumVusl;
    }

    public void setIdCase(String idCase) {
        this.idCase = idCase;
    }

    public String getIdCase() {
        return idCase;
    }

    public void setIdPac(String idPac) {
        this.idPac = idPac;
    }

    public String getIdPac() {
        return idPac;
    }

    public void setNpolis(String nPolis) {
        this.nPolis = nPolis;
    }

    public String getNpolis() {
        return nPolis;
    }

    public void setDs1(String ds1) {
        this.ds1 = ds1;
    }

    public String getDs1() {
        return ds1;
    }

    public void setLocalDate(LocalDate ld) {
        this.ld = ld;
    }

    public LocalDate getLocalDate() {
        return ld;
    }

    public void setSlId(int slId) {
        this.slId = slId;
    }

    public int getSlId() {
        return slId;
    }

    public void setLpu1(String lpu1) {
        this.lpu1 = lpu1;
    }

    public String getLpu1() {
        return lpu1;
    }

    public void setOtd(String otdName) {
        this.otd = otdName;
    }

    public String getOtd() {
        return otd;
    }

    public void setRTY(String RTY) {
        this.RTY = RTY;
    }

    public String getRTY() {
        return RTY;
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

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }

    public double getTarif() {
        return tarif;
    }

    public void setSumM(double sumM) {
        this.sumM = sumM;
    }

    public double getSumM() {
        return sumM;
    }

    public void setSumVusl(String sumVusl) {
        this.sumVusl = sumVusl;
    }

    public String getSumVusl() {
        return sumVusl;
    }

    public static void setDispService(DispService medicalExaminationService) {
        dispService = medicalExaminationService;
    }

    public static DispService getDispService() {
        return dispService;
    }

    public void setComentu(String comentu) {
        this.comentu= comentu;
    }

    public String getComentu() {
        return comentu;
    }
}


