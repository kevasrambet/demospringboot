package com.example.demospringbot.repository;
import com.example.demospringbot.entity.TransaksiPeminjaman;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TransaksiPeminjamanRepository extends JpaRepository<TransaksiPeminjaman, String> {} // ID adalah String