package com.example.demospringbot.entity;

import jakarta.persistence.Entity;

@Entity
public class Majalah extends ItemPerpustakaan {

    private int edisi;
    private String penerbit; // Sesuai diagram, penerbit ada di Majalah

    public Majalah() {}
    public Majalah(String judul, int tahunTerbit, String kodeItem, int edisi, String penerbit) {
        super(judul, tahunTerbit, kodeItem);
        this.edisi = edisi;
        this.penerbit = penerbit;
    }

    @Override
    public void displayInfo() {
        System.out.println("Majalah: " + getJudul());
    }

    // Getters and Setters
    public int getEdisi() { return edisi; }
    public void setEdisi(int edisi) { this.edisi = edisi; }
    public String getPenerbit() { return penerbit; }
    public void setPenerbit(String penerbit) { this.penerbit = penerbit; }
}