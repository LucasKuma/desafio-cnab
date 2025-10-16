package com.kuhlmann.desafioCNAB.model;

import lombok.Getter;

@Getter
public enum Tipos {

    DEBITO(1, "Entrada", '+'),
    BOLETO(2, "Saída", '-'),
    FINANCIAMENTO(3, "Saída", '-'),
    CREDITO(4, "Entrada", '+'),
    RECEBIMENTO_EMPRESTIMO(5, "Entrada", '+'),
    VENDAS(6, "Entrada", '+'),
    RECEBIMENTO_TED(7, "Entrada", '+'),
    RECEBIMENTO_DOC(8, "Entrada", '+'),
    ALUGUEL(9, "Saída", '-')
    ;

    private int id;
    private String natureza;
    private char sinal;

    Tipos(int id, String natureza, char sinal) {
        this.id = id;
        this.natureza = natureza;
        this.sinal = sinal;
    }

    public static Tipos tipoPorId(int id) {
        for (Tipos t : Tipos.values()) {
            if (t.getId() == id) {
                return t;
            }
        }
        throw new IllegalArgumentException("Tipo inválido: " + id);
    }
}
