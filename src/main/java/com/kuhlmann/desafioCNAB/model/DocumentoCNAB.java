package com.kuhlmann.desafioCNAB.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
public class DocumentoCNAB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentoId;

    private Tipos tipos;

    private LocalDate data;

    private Double valor;

    private String cpf;

    private String cartao;

    private LocalTime hora;

    private String donoLoja;

    private String nomeLoja;
}
