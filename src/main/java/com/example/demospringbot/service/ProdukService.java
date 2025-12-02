	
package com.example.demospringbot.service;

import com.example.demospringbot.entity.Produk;
import com.example.demospringbot.repository.ProdukRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdukService {

    private final ProdukRepository produkRepository;

    public ProdukService(ProdukRepository produkRepository) {
        this.produkRepository = produkRepository;
    }

    public List<Produk> getAllProduk() {
        return produkRepository.findAll();
    }

    public void saveProduk(Produk produk) {
        produkRepository.save(produk);
    }

    public Produk getProdukById(Long id) {
        return produkRepository.findById(id).orElse(null);
    }

    public void deleteProduk(Long id) {
        produkRepository.deleteById(id);
    }
}
