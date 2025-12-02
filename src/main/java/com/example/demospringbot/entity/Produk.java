package com.example.demospringbot.entity;

import jakarta.persistence.*;

@Entity
public class Produk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipe;
    private String produsen;
    private int ram;

    // Constructor kosong
    public Produk() {}

    // Constructor dengan parameter
    public Produk(String tipe, String produsen, int ram) {
        this.tipe = tipe;
        this.produsen = produsen;
        this.ram = ram;
    }

    // Getter & Setter
    public String getTipe() {
        return tipe;
    }

    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    public String getProdusen() {
        return produsen;
    }

    public void setProdusen(String produsen) {
        this.produsen = produsen;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public Long getId() {
        return id;
    }
}
