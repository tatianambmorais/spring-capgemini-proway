package com.example.demo.service;

import com.example.demo.domain.Animal;
import com.example.demo.repository.AnimalRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class AnimalService {

    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }
    public Animal cadastrarAnimal(Animal animal) {
        Animal animalCadastrado = new Animal();
        animalCadastrado.setId(animal.getId());
        animalCadastrado.setName(animal.getName());
        animalCadastrado.setEspecie(animal.getEspecie());
        animalCadastrado.setIdade(animal.getIdade());
        animalRepository.save(animalCadastrado);

        return  animalCadastrado;
    }

    public List<Animal> listarAnimais() {
        return animalRepository.findAll();
    }

    public Animal buscarAnimalPorId(int id) {
        return animalRepository.findById(id).orElse(null);
    }

    public  List<Animal> buscarAnimalPorEspecie(String especie) {
        return animalRepository.findByEspecie(especie);
    }

    public List<Animal> buscarAnimaisPorIdadeMaiorQue(int idade) {
        return animalRepository.findByIdadeGreaterThan(idade);
    }

    public boolean deletar(int id) {
        Animal animalParaDeletar = animalRepository.findById(id).orElse(null);
        if (animalParaDeletar != null) {
            animalRepository.delete(animalParaDeletar);
            return true;
        }
        return false;
    }

    public Animal editar(int id, Animal animal) {
        Animal animalParaEditar = animalRepository.findById(id).orElse(null);
        if (animalParaEditar != null) {
            animalParaEditar.setName(animal.getName());
            animalParaEditar.setEspecie(animal.getEspecie());
            animalParaEditar.setIdade(animal.getIdade());
            animalRepository.save(animalParaEditar);
        }
        return animalParaEditar;
    }
}
