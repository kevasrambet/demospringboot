package com.example.demospringbot.service;

import com.example.demospringbot.entity.TransaksiPeminjaman;
import com.example.demospringbot.repository.TransaksiPeminjamanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransaksiPeminjamanService {

    @Autowired
    private TransaksiPeminjamanRepository transaksiRepository;

    public List<TransaksiPeminjaman> getAllTransaksi() { 
        return transaksiRepository.findAll(); 
    }

    public void addTransaksi(TransaksiPeminjaman transaksi) { 
        transaksiRepository.save(transaksi); 
    }

    public void deleteTransaksi(String id) { 
        transaksiRepository.deleteById(id); 
    }
    
    public TransaksiPeminjaman getTransaksiById(String id) {
        return transaksiRepository.findById(id).orElse(null);
    }

    // Update untuk pengembalian buku atau edit data
    public void updateTransaksi(String id, TransaksiPeminjaman updated) {
        if(transaksiRepository.existsById(id)) {
            transaksiRepository.save(updated);
        }
    }
}