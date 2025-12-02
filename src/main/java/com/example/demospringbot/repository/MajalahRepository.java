package com.example.demospringbot.repository;
import com.example.demospringbot.entity.Majalah;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MajalahRepository extends JpaRepository<Majalah, Long> {}