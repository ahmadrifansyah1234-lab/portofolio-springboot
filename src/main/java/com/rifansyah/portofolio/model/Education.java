package com.rifansyah.portofolio.model;

public class Education {
    private String jenjang;
    private String institusi;
    private String tahun;

    public Education() {
    }

    public Education(String jenjang, String institusi, String tahun) {
        this.jenjang = jenjang;
        this.institusi = institusi;
        this.tahun = tahun;
    }

    public String getJenjang() {
        return jenjang;
    }

    public void setJenjang(String jenjang) {
        this.jenjang = jenjang;
    }

    public String getInstitusi() {
        return institusi;
    }

    public void setInstitusi(String institusi) {
        this.institusi = institusi;
    }

    public String getTahun() {
        return tahun;
    }

    public void setTahun(String tahun) {
        this.tahun = tahun;
    }
}
