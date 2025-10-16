package com.kuhlmann.desafioCNAB.model.dto;

import com.kuhlmann.desafioCNAB.model.Tipos;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentoCNABDto {

    private Tipos tipos;

    private LocalDate data;

    private Double valor;

    private String cpf;

    private String cartao;

    private LocalTime hora;

    private String donoLoja;

    private String nomeLoja;
}
