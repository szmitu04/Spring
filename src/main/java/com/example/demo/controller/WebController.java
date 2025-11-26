package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    private final PersonService service;

    public WebController(PersonService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("people", service.getPeople());
        return "list";
    }

    @GetMapping("/person/{id}")
    public String person(Model model, @PathVariable int id) {
        model.addAttribute("person", service.getPerson(id));
        model.addAttribute("id", id);
        return "person";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("person", new Person());
        return "add";
    }

    @PostMapping("/add")
    public String addSubmit(@ModelAttribute Person person) {
        service.addPerson(person);
        return "redirect:/";
    }
}
