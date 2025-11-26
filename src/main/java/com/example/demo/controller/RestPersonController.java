package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class RestPersonController {

    private final PersonService service;

    public RestPersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping
    public List<Person> getPeople() {
        return service.getPeople();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> getPerson(@PathVariable int id) {
        Person p = service.getPerson(id);
        return (p == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(p);
    }

    @PostMapping
    public ResponseEntity<String> addPerson(@RequestBody Person person) {
        service.addPerson(person);
        return ResponseEntity.ok("Dodano");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updatePerson(@PathVariable int id, @RequestBody Person person) {
        if (service.getPerson(id) == null) return ResponseEntity.notFound().build();
        service.setPerson(id, person);
        return ResponseEntity.ok("Zaktualizowano");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePerson(@PathVariable int id) {
        if (service.getPerson(id) == null) return ResponseEntity.notFound().build();
        service.removePerson(id);
        return ResponseEntity.ok("Usunięto");
    }
}
