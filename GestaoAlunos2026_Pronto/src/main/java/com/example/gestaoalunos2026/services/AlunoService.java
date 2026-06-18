package com.example.gestaoalunos2026.services;

import com.example.gestaoalunos2026.model.Aluno;
import com.example.gestaoalunos2026.exceptions.RequisicaoInvalidaException;
import com.example.gestaoalunos2026.exceptions.AcessoNaoAutorizadoException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AlunoService {

    // Simulação de banco de dados em memória
    private final List<Aluno> alunos = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    // Construtor para pré‑popular alguns dados (opcional)
    public AlunoService() {
        alunos.add(new Aluno(idGenerator.getAndIncrement(), "João", "Silva", 
                             "Rua A, 123", "111.111.111-11", "M12345", "Engenharia", "Noturno"));
        alunos.add(new Aluno(idGenerator.getAndIncrement(), "Maria", "Santos", 
                             "Rua B, 456", "222.222.222-22", "M67890", "Direito", "Diurno"));
    }

    public List<Aluno> buscarTodas() {
        return new ArrayList<>(alunos); // retorna cópia para evitar modificações externas
    }

    public Aluno buscarPorId(String id) {
        Long idLong = parseId(id);
        return alunos.stream()
                .filter(a -> a.getId().equals(idLong))
                .findFirst()
                .orElseThrow(() -> new RequisicaoInvalidaException("Aluno não encontrado com ID: " + id));
    }

    public Aluno criar(Aluno aluno) {
        // Validações simples
        if (aluno.getNome() == null || aluno.getNome().trim().isEmpty()) {
            throw new RequisicaoInvalidaException("O nome do aluno é obrigatório");
        }
        if (aluno.getCpf() == null || aluno.getCpf().trim().isEmpty()) {
            throw new RequisicaoInvalidaException("O CPF é obrigatório");
        }
        // Atribui um novo ID
        aluno.setId(idGenerator.getAndIncrement());
        alunos.add(aluno);
        return aluno;
    }

    public Aluno atualizar(Aluno aluno) {
        if (aluno.getId() == null) {
            throw new RequisicaoInvalidaException("ID do aluno é obrigatório para atualização");
        }
        Aluno existente = buscarPorId(aluno.getId().toString());
        // Atualiza os campos (exceto ID)
        existente.setNome(aluno.getNome());
        existente.setSobrenome(aluno.getSobrenome());
        existente.setEndereco(aluno.getEndereco());
        existente.setCpf(aluno.getCpf());
        existente.setNumeroMatricula(aluno.getNumeroMatricula());
        existente.setCurso(aluno.getCurso());
        existente.setPeriodo(aluno.getPeriodo());
        return existente;
    }

    public void deletar(String id) {
        Long idLong = parseId(id);
        Aluno aluno = buscarPorId(id); // já lança exceção se não existir
        alunos.remove(aluno);
    }

    // Método auxiliar para converter String para Long com tratamento
    private Long parseId(String id) {
        try {
            return Long.parseLong(id);
        } catch (NumberFormatException e) {
            throw new RequisicaoInvalidaException("ID inválido: " + id);
        }
    }
}