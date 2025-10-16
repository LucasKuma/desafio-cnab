package com.kuhlmann.desafioCNAB.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class LojaResponse {

    private String nomeLoja;
    private Double saldo;
    private List<DocumentoCNABDto> documentos;
}
