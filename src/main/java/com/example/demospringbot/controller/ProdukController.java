package com.example.demospringbot.controller;

import com.example.demospringbot.entity.Produk;
import com.example.demospringbot.service.ProdukService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produk")
public class ProdukController {

    private final ProdukService produkService;

    public ProdukController(ProdukService produkService) {
        this.produkService = produkService;
    }

    // Halaman utama: daftar + form kosong
    @GetMapping
    public String index(Model model) {
        model.addAttribute("produk", new Produk());  // form kosong
        model.addAttribute("listProduk", produkService.getAllProduk());
        return "produk";
    }

    // Simpan produk (baru / edit)
    @PostMapping("/save")
    public String saveProduk(@ModelAttribute("produk") Produk produk) {
        produkService.saveProduk(produk);
        return "redirect:/produk";
    }

    // Edit produk (mengisi form dengan data produk)
    @GetMapping("/edit/{id}")
    public String editProduk(@PathVariable Long id, Model model) {
        Produk produk = produkService.getProdukById(id);
        model.addAttribute("produk", produk);
        model.addAttribute("listProduk", produkService.getAllProduk());
        return "produk";
    }

    // Hapus produk
    @GetMapping("/delete/{id}")
    public String deleteProduk(@PathVariable Long id) {
        produkService.deleteProduk(id);
        return "redirect:/produk";
    }
}
