package com.example.demospringbot.service;

import com.example.demospringbot.entity.Anggota;
import com.example.demospringbot.repository.AnggotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AnggotaService {

    @Autowired
    private AnggotaRepository anggotaRepository;

    // Untuk validasi login (sesuai diagram)
    public Anggota findAnggota(String anggotaId) {
        return anggotaRepository.findByAnggotaId(anggotaId);
    }
    
    // CRUD Dasar
    public List<Anggota> getAllAnggota() { return anggotaRepository.findAll(); }
    public Anggota getAnggotaById(String id) {
        Optional<Anggota> anggota = anggotaRepository.findById(id);
        return anggota.orElse(null);
    }
    public void addAnggota(Anggota anggota) { anggotaRepository.save(anggota); }
    public void deleteAnggota(String id) { anggotaRepository.deleteById(id); }
    
    public void updateAnggota(String id, Anggota updatedAnggota) {
        Optional<Anggota> existing = anggotaRepository.findById(id);
        if (existing.isPresent()) {
            Anggota anggota = existing.get();
            anggota.setNama(updatedAnggota.getNama());
            anggota.setPassword(updatedAnggota.getPassword());
            anggotaRepository.save(anggota);
        }
    }
}