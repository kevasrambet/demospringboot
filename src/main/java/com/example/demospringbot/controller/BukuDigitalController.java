package com.example.demospringbot.controller;

import com.example.demospringbot.entity.BukuDigital;
import com.example.demospringbot.service.BukuDigitalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/bukudigital") // Base URL: /bukudigital
public class BukuDigitalController {

    private final BukuDigitalService bukuDigitalService;
    public BukuDigitalController(BukuDigitalService bukuDigitalService) { this.bukuDigitalService = bukuDigitalService; }

    @GetMapping
    public String index(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Anggota") == null) {
            request.getSession().setAttribute("redirectUrlPerpus", request.getRequestURI());
            return "redirect:/loginPerpus";
        }
        model.addAttribute("bukudigital", new BukuDigital());
        model.addAttribute("listBukuDigital", bukuDigitalService.getAllBukuDigital());
        model.addAttribute("logAnggota", request.getSession().getAttribute("Anggota"));
        return "bukudigital.html";
    }

    @PostMapping("/save")
    public String saveBukuDigital(@ModelAttribute("bukudigital") BukuDigital buku) {
        if (buku.getId() == null) {
            bukuDigitalService.addBukuDigital(buku);
        } else {
            bukuDigitalService.updateBukuDigital(buku.getId().intValue(), buku);
        }
        return "redirect:/bukudigital";
    }

    @GetMapping("/edit/{id}")
    public String editBukuDigital(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Anggota") == null) {
            request.getSession().setAttribute("redirectUrlPerpus", request.getRequestURI());
            return "redirect:/loginPerpus";
        }
        model.addAttribute("bukudigital", bukuDigitalService.getBukuDigitalById(id.intValue()));
        model.addAttribute("listBukuDigital", bukuDigitalService.getAllBukuDigital());
        model.addAttribute("logAnggota", request.getSession().getAttribute("Anggota"));
        return "bukudigital.html";
    }

    @GetMapping("/delete/{id}")
    public String deleteBukuDigital(@PathVariable Long id) {
        bukuDigitalService.deleteBukuDigital(id.intValue());
        return "redirect:/bukudigital";
    }
}