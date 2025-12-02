package com.example.demospringbot.entity;

import jakarta.persistence.Entity;

@Entity
public class BukuDigital extends ItemPerpustakaan {

    private String formatFile;
    private double ukuranFile; 

    public BukuDigital() {}
    public BukuDigital(String judul, int tahunTerbit, String kodeItem, String formatFile, double ukuranFile) {
        super(judul, tahunTerbit, kodeItem);
        this.formatFile = formatFile;
        this.ukuranFile = ukuranFile;
    }

    @Override
    public void displayInfo() {
        System.out.println("Buku Digital: " + getJudul());
    }

    // Getters and Setters
    public String getFormatFile() { return formatFile; }
    public void setFormatFile(String formatFile) { this.formatFile = formatFile; }
    public double getUkuranFile() { return ukuranFile; }
    public void setUkuranFile(double ukuranFile) { this.ukuranFile = ukuranFile; }
}