package com.example.demospringbot.controller;

import com.example.demospringbot.entity.TransaksiPeminjaman;
import com.example.demospringbot.service.TransaksiPeminjamanService;
import com.example.demospringbot.service.AnggotaService;
import com.example.demospringbot.service.ItemPerpustakaanService; // <-- Ganti BukuService dengan ini
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/transaksi")
public class TransaksiController {

    private final TransaksiPeminjamanService transaksiService;
    private final AnggotaService anggotaService;
    private final ItemPerpustakaanService itemService; // <-- Ganti ini

    public TransaksiController(TransaksiPeminjamanService ts, AnggotaService as, ItemPerpustakaanService is) {
        this.transaksiService = ts;
        this.anggotaService = as;
        this.itemService = is;
    }

    @GetMapping
    public String index(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Anggota") == null) {
            return "redirect:/loginPerpus";
        }

        model.addAttribute("transaksiList", transaksiService.getAllTransaksi());
        model.addAttribute("transaksi", new TransaksiPeminjaman());
        
        model.addAttribute("listAnggota", anggotaService.getAllAnggota());
        
        // SEKARANG MENGAMBIL SEMUA ITEM (Buku, Majalah, MediaDigital)
        model.addAttribute("listItems", itemService.getAllItems()); 
        
        model.addAttribute("logAnggota", request.getSession().getAttribute("Anggota"));
        return "transaksi.html";
    }

    @PostMapping("/save")
    public String saveTransaksi(@ModelAttribute("transaksi") TransaksiPeminjaman transaksi) {
        // Simpan transaksi (ID harus diisi manual atau auto-generated tergantung entity Anda)
        // Di sini kita asumsikan ID diisi manual di form
        transaksiService.addTransaksi(transaksi);
        return "redirect:/transaksi";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteTransaksi(@PathVariable String id) {
        transaksiService.deleteTransaksi(id);
        return "redirect:/transaksi";
    }
}