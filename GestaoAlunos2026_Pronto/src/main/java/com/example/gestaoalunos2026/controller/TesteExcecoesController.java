package com.example.gestaoalunos2026.controller;

import com.example.gestaoalunos2026.exceptions.RequisicaoInvalidaException;
import com.example.gestaoalunos2026.exceptions.AcessoNaoAutorizadoException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teste")
public class TesteExcecoesController {

    @GetMapping("/int/{v1}")
    public String testErroInterno(@PathVariable String v1) {
        // Se o valor for "erro" ou qualquer valor que você escolher, lança RuntimeException
        if ("erro".equalsIgnoreCase(v1)) {
            throw new RuntimeException("Erro interno simulado");
        }
        return "OK - nenhum erro interno";
    }

    @GetMapping("/bad/{v1}")
    public String testBadRequest(@PathVariable String v1) {
        // Se o valor for "invalido" (ou outro) lança RequisicaoInvalidaException
        if ("invalido".equalsIgnoreCase(v1)) {
            throw new RequisicaoInvalidaException("Requisição inválida simulada");
        }
        return "OK - requisição válida";
    }

    @GetMapping("/nao/{v1}")
    public String testNaoAutorizado(@PathVariable String v1) {
        // Se o valor for "naoautorizado" lança AcessoNaoAutorizadoException
        if ("naoautorizado".equalsIgnoreCase(v1)) {
            throw new AcessoNaoAutorizadoException("Acesso não autorizado simulado");
        }
        return "OK - autorizado";
    }
}