package com.example.demospringbot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.JOINED) //  Inheritance
public abstract class ItemPerpustakaan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ID Wajib untuk JPA
    
    // Field dari diagram
    private String judul;
    private int tahunTerbit;
    private String kodeItem; 

    // Constructor
    public ItemPerpustakaan() {}
    public ItemPerpustakaan(String judul, int tahunTerbit, String kodeItem) {
        this.judul = judul;
        this.tahunTerbit = tahunTerbit;
        this.kodeItem = kodeItem;
    }

    public abstract void displayInfo();

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }
    public int getTahunTerbit() { return tahunTerbit; }
    public void setTahunTerbit(int tahunTerbit) { this.tahunTerbit = tahunTerbit; }
    public String getKodeItem() { return kodeItem; }
    public void setKodeItem(String kodeItem) { this.kodeItem = kodeItem; }
}