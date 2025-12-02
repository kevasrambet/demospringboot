package com.example.demospringbot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demospringbot.entity.Person;
import com.example.demospringbot.service.PersonService;


@Controller
public class PersonController {
    @Autowired
    private PersonService personService;


@GetMapping(value={"/person", "/person/"})
public String PersonPage(Model model)
{
    List<Person> personList = personService.getAllPerson();
    model.addAttribute("personList", personList);
    model.addAttribute("personInfo", new Person());
    return "person.html";
}

@GetMapping("/person/{id}")
public String personGetRec(Model model, @PathVariable("id") int id)
{
    List<Person> personList = personService.getAllPerson();
    Person personRec = personService.getPersonById(id);
    model.addAttribute("personList", personList);
    model.addAttribute("personRec", personRec);
    return "person.html";
}

@PostMapping( value={"/person/submit/", "/person/submit/{id}"}, params={"add"})
public String personAdd(@ModelAttribute("personInfo") Person personInfo)
{
    personService.addPerson(personInfo);
    return "redirect:/person";
}

@PostMapping( value="/person/submit/{id}", params={"edit"})
public String personEdit(@ModelAttribute("personInfo") Person personInfo,
                    @PathVariable("id") int id)
{
    personService.updatePerson(id,personInfo);
    return "redirect:/person";
}

@PostMapping( value="/person/submit/{id}", params={"delete"})
public String personDelete(@PathVariable("id") int id)
{
    personService.deletePerson(id);
    return "redirect:/person";
}

}