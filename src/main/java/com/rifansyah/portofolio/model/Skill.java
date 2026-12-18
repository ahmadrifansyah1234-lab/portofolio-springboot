package com.rifansyah.portofolio.model;

public class Skill {
    private String nama;
    private String tingkat;
    private int persentase;

    public Skill() {
    }

    public Skill(String nama, String tingkat, int persentase) {
        this.nama = nama;
        this.tingkat = tingkat;
        this.persentase = persentase;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTingkat() {
        return tingkat;
    }

    public void setTingkat(String tingkat) {
        this.tingkat = tingkat;
    }

    public int getPersentase() {
        return persentase;
    }

    public void setPersentase(int persentase) {
        this.persentase = persentase;
    }
}
