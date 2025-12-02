package com.example.demospringbot.repository;
import com.example.demospringbot.entity.Anggota;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AnggotaRepository extends JpaRepository<Anggota, String> { // ID adalah String
    Anggota findByAnggotaId(String anggotaId); // Untuk login
}