package com.example.gestaoalunos2026.controller;

import com.example.gestaoalunos2026.model.Aluno;
import com.example.gestaoalunos2026.services.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Aluno buscarPorId(@PathVariable String id) {
        return alunoService.buscarPorId(id);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Aluno> buscarTodas() {
        return alunoService.buscarTodas();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, 
                 produces = MediaType.APPLICATION_JSON_VALUE)
    public Aluno criar(@RequestBody Aluno aluno) {
        return alunoService.criar(aluno);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, 
                produces = MediaType.APPLICATION_JSON_VALUE)
    public Aluno atualizar(@RequestBody Aluno aluno) {
        return alunoService.atualizar(aluno);
    }

    @DeleteMapping(value = "/{id}")
    public void deletar(@PathVariable String id) {
        alunoService.deletar(id);
    }
}