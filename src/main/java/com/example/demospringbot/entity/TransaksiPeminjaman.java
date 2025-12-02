package com.example.demospringbot.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat; // <-- IMPORT INI PENTING
import java.util.Date;

@Entity
public class TransaksiPeminjaman {

    @Id
    private String idTransaksi;
    
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd") // Format tanggal agar sesuai dengan input HTML
    private Date tanggalPinjam;
    
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd") // Format tanggal agar sesuai dengan input HTML
    private Date tanggalKembali;

    // Relasi: Banyak Transaksi dimiliki oleh Satu Anggota
    @ManyToOne
    private Anggota anggota;

    // Relasi: Satu Transaksi untuk Satu Item
    @OneToOne 
    private ItemPerpustakaan itemPerpustakaan;

    // Constructors
    public TransaksiPeminjaman() {}

    public TransaksiPeminjaman(String id, Anggota anggota, ItemPerpustakaan item) {
        this.idTransaksi = id;
        this.anggota = anggota;
        this.itemPerpustakaan = item;
        this.tanggalPinjam = new Date(); // Set tanggal pinjam saat ini
    }

    // Method dari diagram
    public void kembalikan() {
        this.tanggalKembali = new Date(); // Set tanggal kembali saat ini
    }

    // Getters and Setters
    public String getIdTransaksi() { return idTransaksi; }
    public void setIdTransaksi(String idTransaksi) { this.idTransaksi = idTransaksi; }
    public Date getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(Date tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }
    public Date getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(Date tanggalKembali) { this.tanggalKembali = tanggalKembali; }
    public Anggota getAnggota() { return anggota; }
    public void setAnggota(Anggota anggota) { this.anggota = anggota; }
    public ItemPerpustakaan getItemPerpustakaan() { return itemPerpustakaan; }
    public void setItemPerpustakaan(ItemPerpustakaan itemPerpustakaan) { this.itemPerpustakaan = itemPerpustakaan; }
}