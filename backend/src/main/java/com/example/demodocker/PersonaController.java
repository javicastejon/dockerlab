package com.example.demodocker;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/personas")
@CrossOrigin
public class PersonaController {
private final PersonaRepository repo;
public PersonaController(PersonaRepository repo) {
this.repo = repo;
}
@GetMapping
public List<Persona> listar() {
return repo.findAll();
}
@PostMapping
public Persona crear(@RequestBody Persona p) {
return repo.save(p);
}
}