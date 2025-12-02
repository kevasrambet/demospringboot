package com.example.demospringbot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demospringbot.entity.Produk;

public interface ProdukRepository extends JpaRepository<Produk, Long> {
}
