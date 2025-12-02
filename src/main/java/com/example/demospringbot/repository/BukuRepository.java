package com.example.demospringbot.repository;
import com.example.demospringbot.entity.Buku;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BukuRepository extends JpaRepository<Buku, Long> {}