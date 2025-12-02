package com.example.demospringbot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demospringbot.entity.Penjualan;

public interface PenjualanRepository extends JpaRepository<Penjualan, Long>{}