package com.example.demospringbot.controller;

import com.example.demospringbot.entity.Buku;
import com.example.demospringbot.service.BukuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/buku") // Base URL: /buku
public class BukuController {

    private final BukuService bukuService;
    public BukuController(BukuService bukuService) { this.bukuService = bukuService; }

    /**
     * Menampilkan halaman utama CRUD Buku.
     * Diproteksi oleh login Anggota.
     */
    @GetMapping
    public String index(Model model, HttpServletRequest request) {
        // Proteksi: Cek sesi "Anggota"
        if (request.getSession().getAttribute("Anggota") == null) {
            request.getSession().setAttribute("redirectUrlPerpus", request.getRequestURI());
            return "redirect:/loginPerpus"; // Arahkan ke login perpus
        }
        
        model.addAttribute("buku", new Buku());
        model.addAttribute("listBuku", bukuService.getAllBuku());
        model.addAttribute("logAnggota", request.getSession().getAttribute("Anggota")); // Info login
        return "buku.html";
    }

    /**
     * Menyimpan data (Add/Update)
     */
    @PostMapping("/save")
    public String saveBuku(@ModelAttribute("buku") Buku buku) {
        if (buku.getId() == null) {
            bukuService.addBuku(buku);
        } else {
            bukuService.updateBuku(buku.getId().intValue(), buku);
        }
        return "redirect:/buku";
    }

    /**
     * Mengambil data untuk form Edit.
     */
    @GetMapping("/edit/{id}")
    public String editBuku(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Anggota") == null) {
            request.getSession().setAttribute("redirectUrlPerpus", request.getRequestURI());
            return "redirect:/loginPerpus";
        }
        
        model.addAttribute("buku", bukuService.getBukuById(id.intValue()));
        model.addAttribute("listBuku", bukuService.getAllBuku());
        model.addAttribute("logAnggota", request.getSession().getAttribute("Anggota"));
        return "buku.html";
    }

    /**
     * Menghapus data.
     */
    @GetMapping("/delete/{id}")
    public String deleteBuku(@PathVariable Long id) {
        bukuService.deleteBuku(id.intValue());
        return "redirect:/buku";
    }
}