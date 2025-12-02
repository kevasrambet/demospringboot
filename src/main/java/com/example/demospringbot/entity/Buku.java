package com.example.demospringbot.entity;

import jakarta.persistence.Entity;

@Entity
public class Buku extends ItemPerpustakaan {

    private String penulis;
    private int jumlahHalaman;

    public Buku() {}
    public Buku(String judul, int tahunTerbit, String kodeItem, String penulis, int jumlahHalaman) {
        super(judul, tahunTerbit, kodeItem);
        this.penulis = penulis;
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void displayInfo() {
        System.out.println("Buku: " + getJudul());
    }

    // Getters and Setters
    public String getPenulis() { return penulis; }
    public void setPenulis(String penulis) { this.penulis = penulis; }
    public int getJumlahHalaman() { return jumlahHalaman; }
    public void setJumlahHalaman(int jumlahHalaman) { this.jumlahHalaman = jumlahHalaman; }
}