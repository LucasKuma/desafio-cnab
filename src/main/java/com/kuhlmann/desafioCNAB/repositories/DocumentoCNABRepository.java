package com.kuhlmann.desafioCNAB.repositories;

import com.kuhlmann.desafioCNAB.model.DocumentoCNAB;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentoCNABRepository extends JpaRepository<DocumentoCNAB, Long> {
    List<DocumentoCNAB> findDocumentoCNABByNomeLoja(String nomeLoja);
}
