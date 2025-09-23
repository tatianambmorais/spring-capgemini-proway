package com.example.demo.service;

import com.example.demo.domain.dto.AnimalDTO;
import com.example.demo.domain.model.Animal;
import com.example.demo.repository.AnimalRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class AnimalService {

    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }
    public Animal cadastrarAnimal(AnimalDTO dto) {
        Animal animalCadastrado = Animal.builder()
                .nome(dto.nome())
                .especie(dto.especie())
                .idade(dto.idade())
                .build();
        return animalRepository.save(animalCadastrado);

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

    public Animal editar(int id, AnimalDTO dto) {
        Animal animalParaEditar = animalRepository.findById(id).orElse(null);
        if (animalParaEditar != null) {
            animalParaEditar = Animal.builder()
                    .nome(dto.nome())
                    .especie(dto.especie())
                    .idade(dto.idade())
                    .build();
            return animalRepository.save(animalParaEditar);
        }
        return null;
    }

}
