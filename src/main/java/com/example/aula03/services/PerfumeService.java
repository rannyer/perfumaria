package com.example.aula03.services;

import com.example.aula03.models.Perfume;
import com.example.aula03.repositories.PerfumeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PerfumeService {
    private final PerfumeRepository perfumeRepository;

    public PerfumeService(PerfumeRepository perfumeRepository) {
        this.perfumeRepository = perfumeRepository;
    }

    public List<Perfume> buscarTodos(){
        return perfumeRepository.findAll();
    }
    public Perfume criar(Perfume perfume){
        return perfumeRepository.save(perfume);
    }
    public List<Perfume> buscarPorMarca(Long id){
        return perfumeRepository.findByMarcaId(id);
    }
}
