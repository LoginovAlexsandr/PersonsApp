package com.example.personsapp.repository;

import com.example.personsapp.model.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PersonRepositoryImpl {

    @PersistenceContext
    private EntityManager em;

    public List<Person> getPersonsByCity(String city) {
        return em.createQuery(
                        "SELECT p FROM Person p WHERE p.cityOfLiving = :city", Person.class)
                .setParameter("city", city)
                .getResultList();
    }
}