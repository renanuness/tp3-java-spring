package com.renan.tp3.domain.interfaces.repositories;

import com.renan.tp3.domain.models.AvaliacaoFisica;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

@Repository
public interface AvaliacaoFisicaMongoRepository extends MongoRepository<AvaliacaoFisica, String>{
    List<AvaliacaoFisica> findByAlunoId(Long alunoId);
}
