package com.example.demospringbot.service;

import com.example.demospringbot.entity.Buku;
import com.example.demospringbot.repository.BukuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BukuService {

    @Autowired
    private BukuRepository bukuRepository;

    public List<Buku> getAllBuku() { return bukuRepository.findAll(); }
    public Buku getBukuById(int id) { // Kita gunakan int untuk ID Long
        Optional<Buku> buku = bukuRepository.findById((long) id);
        return buku.orElse(null);
    }
    public void addBuku(Buku buku) { bukuRepository.save(buku); }
    public void deleteBuku(int id) { bukuRepository.deleteById((long) id); }
    
    public void updateBuku(int id, Buku updatedBuku) {
        Optional<Buku> existing = bukuRepository.findById((long) id);
        if (existing.isPresent()) {
            Buku buku = existing.get();
            // Update fields (Parent)
            buku.setJudul(updatedBuku.getJudul());
            buku.setTahunTerbit(updatedBuku.getTahunTerbit());
            buku.setKodeItem(updatedBuku.getKodeItem());
            // Update fields (Child)
            buku.setPenulis(updatedBuku.getPenulis());
            buku.setJumlahHalaman(updatedBuku.getJumlahHalaman());
            bukuRepository.save(buku);
        }
    }
}