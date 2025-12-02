package com.example.demospringbot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Anggota implements UserLogin {

    @Id
    private String anggotaId; // ID Anggota (String)
    
    private String nama;
    private String password; // Tambahkan password untuk login
    
    public Anggota() {}
    public Anggota(String anggotaId, String nama, String password) {
        this.anggotaId = anggotaId;
        this.nama = nama;
        this.password = password;
    }

    // Getters and Setters
    public String getAnggotaId() { return anggotaId; }
    public void setAnggotaId(String anggotaId) { this.anggotaId = anggotaId; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}