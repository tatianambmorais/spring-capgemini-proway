package com.example.demo.repository;

import com.example.demo.domain.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {
    public  List<Animal> findByEspecie(String especie);
    public List<Animal> findByIdadeGreaterThan(int idade);

}
