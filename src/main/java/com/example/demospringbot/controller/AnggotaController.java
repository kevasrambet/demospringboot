package com.example.demospringbot.controller;

import com.example.demospringbot.entity.Anggota;
import com.example.demospringbot.service.AnggotaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;



@Controller
@RequestMapping("/anggota") 
public class AnggotaController {

    private final AnggotaService anggotaService;
    
    // Injeksi AnggotaService
    public AnggotaController(AnggotaService anggotaService) {
        this.anggotaService = anggotaService;
    }

    // --- MAPPING GET /anggota (Halaman Utama) ---
    @GetMapping
    public String index(Model model, HttpServletRequest request) {
        // Proteksi Halaman: Hanya Anggota yang sudah login yang bisa melihat
        if (request.getSession().getAttribute("Anggota") == null) {
            String requestUri = request.getRequestURI(); 
            request.getSession().setAttribute("redirectUrlPerpus", requestUri);
            return "redirect:/loginPerpus";
        }
        
        model.addAttribute("anggota", new Anggota()); 
        model.addAttribute("listAnggota", anggotaService.getAllAnggota());
        model.addAttribute("logAnggota", request.getSession().getAttribute("Anggota"));
        return "anggota.html";
    }

    // --- MAPPING POST /anggota/save (Add/Update) ---
    @PostMapping("/save")
    public String saveAnggota(@ModelAttribute("anggota") Anggota anggota) {
        // Cek apakah ini update (ID sudah ada)
        if (anggotaService.getAnggotaById(anggota.getAnggotaId()) != null) {
            anggotaService.updateAnggota(anggota.getAnggotaId(), anggota);
        } else {
            anggotaService.addAnggota(anggota);
        }
        return "redirect:/anggota";
    }

    // --- MAPPING GET /anggota/edit/{id} ---
    @GetMapping("/edit/{id}")
    public String editAnggota(@PathVariable("id") String anggotaId, Model model, HttpServletRequest request) {
        // Proteksi Halaman
        if (request.getSession().getAttribute("Anggota") == null) {
            String requestUri = request.getRequestURI(); 
            request.getSession().setAttribute("redirectUrlPerpus", requestUri);
            return "redirect:/loginPerpus";
        }
        
        Anggota anggotaRec = anggotaService.getAnggotaById(anggotaId);
        
        model.addAttribute("anggota", anggotaRec); // Data anggota yang akan diedit
        model.addAttribute("listAnggota", anggotaService.getAllAnggota());
        model.addAttribute("logAnggota", request.getSession().getAttribute("Anggota"));
        return "anggota.html";
    }

    // --- MAPPING GET /anggota/delete/{id} ---
    @GetMapping("/delete/{id}")
    public String deleteAnggota(@PathVariable("id") String anggotaId) {
        anggotaService.deleteAnggota(anggotaId);
        return "redirect:/anggota";
    }
}