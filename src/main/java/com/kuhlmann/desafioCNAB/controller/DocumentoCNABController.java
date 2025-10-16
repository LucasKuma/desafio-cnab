package com.kuhlmann.desafioCNAB.controller;

import com.kuhlmann.desafioCNAB.model.dto.DocumentoCNABDto;
import com.kuhlmann.desafioCNAB.model.dto.LojaResponse;
import com.kuhlmann.desafioCNAB.service.DocumentoCNABService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
public class DocumentoCNABController {

    @Autowired
    DocumentoCNABService documentoCNABService;

    @PostMapping("/cnab")
    public ResponseEntity<Void> parseCNAB(@RequestParam("file") MultipartFile arquivo) {
        documentoCNABService.parseCNAB(arquivo);
        return new ResponseEntity<>(HttpStatus.OK);
    }

   @GetMapping("/documentos")
   public ResponseEntity<List<DocumentoCNABDto>> getAllDocuments() {
        return new ResponseEntity<>(documentoCNABService.getAllDocuments(), HttpStatus.FOUND);
   }

   @GetMapping("/operacoes")
    public ResponseEntity<List<LojaResponse>> getLojasOperacoes() {
        return new ResponseEntity<>(documentoCNABService.getLojasOp(), HttpStatus.FOUND);
   }
}
