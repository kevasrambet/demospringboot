package com.example.demospringbot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demospringbot.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Long>{}