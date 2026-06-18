package com.example.gestaoalunos2026.model;

import java.io.Serializable;
import java.util.Objects;

public class Aluno implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String nome;
    private String sobrenome;
    private String endereco;
    private String cpf;
    private String numeroMatricula;
    private String curso;
    private String periodo;

    // Construtor padrão (obrigatório)
    public Aluno() {
    }

    // Construtor com todos os atributos (opcional, mas útil)
    public Aluno(Long id, String nome, String sobrenome, String endereco, 
                 String cpf, String numeroMatricula, String curso, String periodo) {
        this.id = id;
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.endereco = endereco;
        this.cpf = cpf;
        this.numeroMatricula = numeroMatricula;
        this.curso = curso;
        this.periodo = periodo;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNumeroMatricula() { return numeroMatricula; }
    public void setNumeroMatricula(String numeroMatricula) { this.numeroMatricula = numeroMatricula; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }

    // equals e hashCode com base em todos os atributos
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Aluno aluno = (Aluno) o;
        return Objects.equals(id, aluno.id) &&
               Objects.equals(nome, aluno.nome) &&
               Objects.equals(sobrenome, aluno.sobrenome) &&
               Objects.equals(endereco, aluno.endereco) &&
               Objects.equals(cpf, aluno.cpf) &&
               Objects.equals(numeroMatricula, aluno.numeroMatricula) &&
               Objects.equals(curso, aluno.curso) &&
               Objects.equals(periodo, aluno.periodo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, sobrenome, endereco, cpf, numeroMatricula, curso, periodo);
    }
}