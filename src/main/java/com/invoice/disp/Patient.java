package com.invoice.disp;

public class Patient {
    private String idPac;
    private String fam;
    private String im;
    private String ot;
    private String w;
    private String dateOfBirth;

    public Patient(String idPac, String fam, String im, String ot, String w, String dateOfBirth) {
        this.idPac = idPac;
        this.fam = fam;
        this.im = im;
        this.ot = ot;
        this.w = w;
        this.dateOfBirth = dateOfBirth;
    }

    public String getIdPac() {
        return idPac;
    }

    public void setIdPac(String idPac) {
        this.idPac = idPac;
    }
    public String getFam() {
        return fam;
    }

    public void setFam(String fam) {
        this.fam = fam;
    }

    public String getIm() {
        return im;
    }

    public void setIm(String im) {
        this.im = im;
    }

    public String getOt() {
        return ot;
    }

    public void setOt(String ot) {
        this.ot = ot;
    }

    public String getW() {
        return w;
    }

    public void setW(String w) {
        this.w = w;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}
