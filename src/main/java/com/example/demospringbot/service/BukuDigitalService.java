package com.example.demospringbot.service;

import com.example.demospringbot.entity.BukuDigital;
import com.example.demospringbot.repository.BukuDigitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BukuDigitalService {

    @Autowired
    private BukuDigitalRepository bukuDigitalRepository;

    public List<BukuDigital> getAllBukuDigital() { return bukuDigitalRepository.findAll(); }
    public BukuDigital getBukuDigitalById(int id) {
        Optional<BukuDigital> buku = bukuDigitalRepository.findById((long) id);
        return buku.orElse(null);
    }
    public void addBukuDigital(BukuDigital buku) { bukuDigitalRepository.save(buku); }
    public void deleteBukuDigital(int id) { bukuDigitalRepository.deleteById((long) id); }
    
    public void updateBukuDigital(int id, BukuDigital updatedBuku) {
        Optional<BukuDigital> existing = bukuDigitalRepository.findById((long) id);
        if (existing.isPresent()) {
            BukuDigital buku = existing.get();
            // Update fields (Parent)
            buku.setJudul(updatedBuku.getJudul());
            buku.setTahunTerbit(updatedBuku.getTahunTerbit());
            buku.setKodeItem(updatedBuku.getKodeItem());
            // Update fields (Child)
            buku.setFormatFile(updatedBuku.getFormatFile());
            buku.setUkuranFile(updatedBuku.getUkuranFile());
            bukuDigitalRepository.save(buku);
        }
    }
}