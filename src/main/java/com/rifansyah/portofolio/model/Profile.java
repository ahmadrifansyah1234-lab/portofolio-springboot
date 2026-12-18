package com.rifansyah.portofolio.model;

import java.util.List;

public class Profile {
    private String nama;
    private String nim;
    private String prodi;
    private String kampus;
    private String foto;
    private String deskripsi;
    private String email;
    private String github;
    private List<Education> pendidikan;

    public Profile() {
    }

    public Profile(String nama, String nim, String prodi, String kampus, String foto,
                   String deskripsi, String email, String github, List<Education> pendidikan) {
        this.nama = nama;
        this.nim = nim;
        this.prodi = prodi;
        this.kampus = kampus;
        this.foto = foto;
        this.deskripsi = deskripsi;
        this.email = email;
        this.github = github;
        this.pendidikan = pendidikan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getProdi() {
        return prodi;
    }

    public void setProdi(String prodi) {
        this.prodi = prodi;
    }

    public String getKampus() {
        return kampus;
    }

    public void setKampus(String kampus) {
        this.kampus = kampus;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGithub() {
        return github;
    }

    public void setGithub(String github) {
        this.github = github;
    }

    public List<Education> getPendidikan() {
        return pendidikan;
    }

    public void setPendidikan(List<Education> pendidikan) {
        this.pendidikan = pendidikan;
    }
}
