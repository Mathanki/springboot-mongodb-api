package com.example.springboot_mongodb_api.service;

import com.example.springboot_mongodb_api.collection.Person;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

public interface PersonService {
    String save(Person person);

    List<Person> getPersonStartWith(String name);

    void delete(String id);

    List<Person> getByPersonAge(Integer minAge, Integer maxAge);

    List<Document> getOldestPersonByCity();

    List<Document> getPopulationByCity();

    Page<Person> search(String name, Integer minAge, Integer maxAge, String city, Pageable pageable);
}
