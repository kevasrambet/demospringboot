package com.example.demospringbot.service;

import com.example.demospringbot.entity.Majalah;
import com.example.demospringbot.repository.MajalahRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MajalahService {

    @Autowired
    private MajalahRepository majalahRepository;

    public List<Majalah> getAllMajalah() { return majalahRepository.findAll(); }
    public Majalah getMajalahById(int id) {
        Optional<Majalah> majalah = majalahRepository.findById((long) id);
        return majalah.orElse(null);
    }
    public void addMajalah(Majalah majalah) { majalahRepository.save(majalah); }
    public void deleteMajalah(int id) { majalahRepository.deleteById((long) id); }
    
    public void updateMajalah(int id, Majalah updatedMajalah) {
        Optional<Majalah> existing = majalahRepository.findById((long) id);
        if (existing.isPresent()) {
            Majalah majalah = existing.get();
            // Update fields (Parent)
            majalah.setJudul(updatedMajalah.getJudul());
            majalah.setTahunTerbit(updatedMajalah.getTahunTerbit());
            majalah.setKodeItem(updatedMajalah.getKodeItem());
            // Update fields (Child)
            majalah.setEdisi(updatedMajalah.getEdisi());
            majalah.setPenerbit(updatedMajalah.getPenerbit());
            majalahRepository.save(majalah);
        }
    }
}