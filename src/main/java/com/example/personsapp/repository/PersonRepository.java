package com.example.personsapp.repository;

import com.example.personsapp.model.Person;
import com.example.personsapp.model.PersonId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    // 1. Поиск по городу
    List<Person> findByCityOfLiving(String city);

    // 2. Все персоны младше заданного возраста, отсортированные по возрасту по возрастанию
    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(int age);

    // 3. Поиск по имени и фамилии (уникальный составной ключ) → возвращаем Optional
    Optional<Person> findByIdNameAndIdSurname(String name, String surname);
}