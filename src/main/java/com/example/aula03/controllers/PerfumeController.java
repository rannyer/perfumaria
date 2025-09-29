package com.example.aula03.controllers;

import com.example.aula03.models.Perfume;
import com.example.aula03.services.PerfumeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/perfumes")
public class PerfumeController {
    public final PerfumeService perfumeService;

    public PerfumeController(PerfumeService perfumeService) {
        this.perfumeService = perfumeService;
    }

    @GetMapping
    public ResponseEntity<List<Perfume>> pegarTodas(){
        return ResponseEntity.ok(perfumeService.buscarTodos());
    }
    @GetMapping("/marca/{id}")
    public ResponseEntity<List<Perfume>> pegarPorMarca(@PathVariable Long id){
        return ResponseEntity.ok(perfumeService.buscarPorMarca(id));
    }
    @PostMapping
    public ResponseEntity<Perfume> criarPerfume(@RequestBody Perfume perfume){
        return ResponseEntity.ok(perfumeService.criar(perfume));
    }
}
