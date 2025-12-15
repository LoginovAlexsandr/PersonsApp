package com.example.personsapp.controller;

import com.example.personsapp.model.Person;
import com.example.personsapp.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository repository;

    @Autowired
    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    // Существующий эндпоинт
    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(@RequestParam("city") String city) {
        return repository.findByCityOfLiving(city);
    }

    // Новый: персоны младше заданного возраста, отсортированные по возрасту
    @GetMapping("/younger-than")
    public List<Person> getPersonsYoungerThan(@RequestParam("age") int age) {
        return repository.findByIdAgeLessThanOrderByIdAgeAsc(age);
    }

    // Новый: поиск по имени и фамилии
    @GetMapping("/by-name-surname")
    public ResponseEntity<Person> getPersonByNameAndSurname(
            @RequestParam("name") String name,
            @RequestParam("surname") String surname) {

        return repository.findByIdNameAndIdSurname(name, surname)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}