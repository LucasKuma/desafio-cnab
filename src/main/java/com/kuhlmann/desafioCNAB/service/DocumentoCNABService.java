package com.kuhlmann.desafioCNAB.service;

import com.kuhlmann.desafioCNAB.model.dto.DocumentoCNABDto;
import com.kuhlmann.desafioCNAB.model.dto.LojaResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface DocumentoCNABService {

    void parseCNAB(MultipartFile cnabTxt);

    List<LojaResponse> getLojasOp();

    List<DocumentoCNABDto> getAllDocuments();

}
