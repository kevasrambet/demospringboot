package com.example.demospringbot.controller;

import com.example.demospringbot.entity.Anggota;
import com.example.demospringbot.service.AnggotaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class PerpusLoginController {

    private final AnggotaService anggotaService;
    
    // Injeksi AnggotaService melalui Constructor
    public PerpusLoginController(AnggotaService anggotaService) {
        this.anggotaService = anggotaService;
    }

    // =================================================================
    // FITUR LOGIN
    // =================================================================

    // 1. Menampilkan Halaman Login
    @GetMapping("/loginPerpus")
    public String loginPage(HttpServletRequest request) {
        // Cek jika user sudah login, langsung arahkan ke halaman utama (buku)
        if (request.getSession().getAttribute("Anggota") != null) {
            return "redirect:/buku";
        }
        return "loginPerpus.html";
    }

    // 2. Memproses Validasi Login
    @PostMapping("/validateLoginPerpus")
    public String validateLogin(
            @RequestParam("anggotaId") String anggotaId, // Sesuai name di form login
            @RequestParam("password") String password,   // Sesuai name di form login
            HttpServletRequest request,
            Model model
    ) {
        // Cari anggota berdasarkan ID
        Anggota anggota = anggotaService.findAnggota(anggotaId);

        // Validasi: Anggota ada DAN Password cocok
        if (anggota != null && password.equals(anggota.getPassword())) {
            
            // Login Berhasil: Simpan objek anggota ke dalam Session
            HttpSession session = request.getSession();
            session.setAttribute("Anggota", anggota);
            
            // --- LOGIKA REDIRECT CERDAS ---
            // Cek apakah ada URL tujuan yang tersimpan sebelumnya
            String redirectUrl = (String) session.getAttribute("redirectUrlPerpus");
            
            if (redirectUrl != null && !redirectUrl.isEmpty()) {
                // Hapus URL dari sesi dan arahkan ke sana
                session.removeAttribute("redirectUrlPerpus");
                return "redirect:" + redirectUrl;
            }
            
            // Jika tidak ada URL tujuan, arahkan ke halaman default (buku)
            return "redirect:/buku";
        }

        // Login Gagal: Kembalikan ke halaman login dengan pesan error
        model.addAttribute("error", "ID Anggota atau Password salah!");
        return "loginPerpus.html";
    }

    // =================================================================
    // FITUR LOGOUT
    // =================================================================

    @GetMapping(value="/logoutPerpus")
    public String logout(HttpServletRequest request) {
        // Hapus atribut Anggota dari sesi
        request.getSession().removeAttribute("Anggota");
        // Opsional: Matikan seluruh sesi
        // request.getSession().invalidate();
        
        return "redirect:/loginPerpus";
    }

    // =================================================================
    // FITUR REGISTRASI (DAFTAR BARU)
    // =================================================================

    // 1. Menampilkan Halaman Pendaftaran
    @GetMapping("/registerPerpus")
    public String registerPage(Model model) {
        // Kirim objek Anggota kosong untuk form pendaftaran
        model.addAttribute("anggota", new Anggota());
        return "registerPerpus.html";
    }

    // 2. Menyimpan Data Anggota Baru
    @PostMapping("/registerPerpus/save")
    public String saveRegister(@ModelAttribute("anggota") Anggota anggota) {
        // Simpan data ke database melalui service
        // Catatan: Di aplikasi nyata, password sebaiknya di-enkripsi dulu di sini
        anggotaService.addAnggota(anggota);
        
        // Setelah berhasil daftar, arahkan pengguna ke halaman login
        return "redirect:/loginPerpus";
    }
}