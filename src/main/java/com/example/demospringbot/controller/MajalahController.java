package com.example.demospringbot.controller;

import com.example.demospringbot.entity.Majalah;
import com.example.demospringbot.service.MajalahService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/majalah") // Base URL: /majalah
public class MajalahController {

    private final MajalahService majalahService;
    public MajalahController(MajalahService majalahService) { this.majalahService = majalahService; }

    @GetMapping
    public String index(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Anggota") == null) {
            request.getSession().setAttribute("redirectUrlPerpus", request.getRequestURI());
            return "redirect:/loginPerpus";
        }
        model.addAttribute("majalah", new Majalah());
        model.addAttribute("listMajalah", majalahService.getAllMajalah());
        model.addAttribute("logAnggota", request.getSession().getAttribute("Anggota"));
        return "majalah.html";
    }

    @PostMapping("/save")
    public String saveMajalah(@ModelAttribute("majalah") Majalah majalah) {
        if (majalah.getId() == null) {
            majalahService.addMajalah(majalah);
        } else {
            majalahService.updateMajalah(majalah.getId().intValue(), majalah);
        }
        return "redirect:/majalah";
    }

    @GetMapping("/edit/{id}")
    public String editMajalah(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Anggota") == null) {
            request.getSession().setAttribute("redirectUrlPerpus", request.getRequestURI());
            return "redirect:/loginPerpus";
        }
        model.addAttribute("majalah", majalahService.getMajalahById(id.intValue()));
        model.addAttribute("listMajalah", majalahService.getAllMajalah());
        model.addAttribute("logAnggota", request.getSession().getAttribute("Anggota"));
        return "majalah.html";
    }

    @GetMapping("/delete/{id}")
    public String deleteMajalah(@PathVariable Long id) {
        majalahService.deleteMajalah(id.intValue());
        return "redirect:/majalah";
    }
}