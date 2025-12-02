package com.example.demospringbot.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringbot.entity.Person;
import com.example.demospringbot.repository.PersonRepository;
import java.util.List;

@Service
public class PersonService {
    @Autowired
    private PersonRepository personRepository;
    public List<Person> getAllPerson() {
        return personRepository.findAll();
    }

    public Person addPerson(Person obj) {
        Long id = null;
        obj.setId(id);
        return personRepository.save(obj);
    }

    public Person getPersonById(long id) {
        return personRepository.findById(id).orElse(null);
    }

    public Person updatePerson(long id, Person obj) {
    obj.setId(id);
        return personRepository.save(obj);
    }

    public void deletePerson(long id) {
    personRepository.deleteById(id);
    }
}