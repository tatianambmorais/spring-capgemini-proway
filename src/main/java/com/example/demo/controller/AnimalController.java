package com.example.demo.controller;

import com.example.demo.domain.Animal;
import com.example.demo.service.AnimalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/animais")
public class AnimalController {
    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @PostMapping
    public ResponseEntity<Animal> cadastrarAnimal(@RequestBody Animal animal) {
        Animal criado = animalService.cadastrarAnimal(animal);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @GetMapping
    public ResponseEntity<List<Animal>> listarAnimais() {
        List<Animal> animais = animalService.listarAnimais();
        return animais.isEmpty() ? ResponseEntity.noContent().build() :
                ResponseEntity.ok(animais);
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<Animal> buscarAnimalPorId(@PathVariable int id) {
        Animal animal = animalService.buscarAnimalPorId(id);
        return animal != null? ResponseEntity.ok(animal) :
                ResponseEntity.notFound().build();
    }

    @GetMapping("/buscar/especie/{especie}")
    public ResponseEntity<List<Animal>> buscarAnimalPorEspecie(@PathVariable String especie) {
        List<Animal> animais = animalService.buscarAnimalPorEspecie(especie);
        return animais.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(animais);

    }


    @GetMapping("/idade-maior-que/{idade}")
    public ResponseEntity<List<Animal>> buscarAnimalIdadeMaiorQue(@PathVariable int idade) {
        List<Animal> animais = animalService.buscarAnimaisPorIdadeMaiorQue(idade);
        return animais.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(animais);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable int id) {
        boolean deletado = animalService.deletar(id);
        return deletado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Animal> editar(@PathVariable int id, @RequestBody Animal animal) {
        Animal atualizado = animalService.editar(id, animal);
        return atualizado != null ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

}
