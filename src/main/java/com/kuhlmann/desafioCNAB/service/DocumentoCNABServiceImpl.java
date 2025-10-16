package com.kuhlmann.desafioCNAB.service;

import com.kuhlmann.desafioCNAB.model.DocumentoCNAB;
import com.kuhlmann.desafioCNAB.model.Tipos;
import com.kuhlmann.desafioCNAB.model.dto.DocumentoCNABDto;
import com.kuhlmann.desafioCNAB.model.dto.LojaResponse;
import com.kuhlmann.desafioCNAB.repositories.DocumentoCNABRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Service
public class DocumentoCNABServiceImpl implements DocumentoCNABService {

    @Autowired
    DocumentoCNABRepository documentoCNABRepository;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public void parseCNAB(MultipartFile cnabTxt) {

        DateTimeFormatter parser = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter timeParser = DateTimeFormatter.ofPattern("HHmmss");

        try(Scanner scanner = new Scanner(cnabTxt.getInputStream())) {

            while(scanner.hasNextLine() ) {
                String line = scanner.nextLine();
                String tipo = line.substring(0, 1);
                String data = line.substring(1, 9);
                String valor = line.substring(9, 19);
                String cpf = line.substring(19, 30);
                String cartao = line.substring(30, 42);
                String hora = line.substring(42, 48);
                String donoLoja = line.substring(48, 62).trim();
                String nomeLoja = line.substring(62).trim();

                int valTipo = Integer.parseInt(tipo);

                LocalDate date = LocalDate.parse(data, parser);

                Double valorD = Double.parseDouble(valor);
                if (Tipos.tipoPorId(valTipo).getSinal() == '-'){
                    valorD /= 100;
                    valorD *= -1;
                } else {
                    valorD /= 100;
                }

                String cpfFormatado = cpf.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");

                LocalTime horaParseada = LocalTime.parse(hora, timeParser);

                DocumentoCNABDto newCnab = new DocumentoCNABDto(Tipos.tipoPorId(valTipo),
                        date, valorD, cpfFormatado, cartao, horaParseada,
                        donoLoja, nomeLoja);

                documentoCNABRepository.save(modelMapper.map(newCnab, DocumentoCNAB.class));
            }

        } catch (FileNotFoundException e) {
            System.err.println("Arquivo "  + cnabTxt + " não encontrado");
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<LojaResponse> getLojasOp() {
        List<DocumentoCNABDto> documentosDTO = getAllDocuments();

        List<String> existingLojas = new ArrayList<>();

        List<LojaResponse> lojas = new ArrayList<>();

        for (DocumentoCNABDto d : documentosDTO) {
            if (!existingLojas.contains(d.getNomeLoja())) {
                existingLojas.add(d.getNomeLoja());
                List<DocumentoCNAB> documentosLoja = documentoCNABRepository.findDocumentoCNABByNomeLoja(d.getNomeLoja());
                Double saldo = 0.0;
                for (DocumentoCNAB doc : documentosLoja) {
                    saldo += doc.getValor();
                }

                List<DocumentoCNABDto> documentos = documentoCNABRepository.findDocumentoCNABByNomeLoja(d.getNomeLoja())
                        .stream().map(documentoCNAB -> modelMapper.map(documentoCNAB, DocumentoCNABDto.class)).toList();
                LojaResponse lojaResponse = new LojaResponse(d.getNomeLoja(), saldo, documentos);
                lojas.add(lojaResponse);
            }
        }

        return lojas;
    }

    @Override
    public List<DocumentoCNABDto> getAllDocuments() {

        List<DocumentoCNAB> documentosCNAB = documentoCNABRepository.findAll();

        List<DocumentoCNABDto> documentosDTO = documentosCNAB.stream().map(
                d -> modelMapper.map(d, DocumentoCNABDto.class)
        ).toList();

        return documentosDTO;
    }
}
