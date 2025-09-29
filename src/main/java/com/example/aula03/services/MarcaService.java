package com.example.aula03.services;

import com.example.aula03.models.Marca;
import com.example.aula03.repositories.MarcaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MarcaService {
    private final MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    @Transactional(readOnly = true)
    public List<Marca> buscarTodos(){
        return marcaRepository.findAll();
    }

    public Marca criar(Marca marca){
        return marcaRepository.save(marca);
    }





}
