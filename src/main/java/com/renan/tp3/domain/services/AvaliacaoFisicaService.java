package com.renan.tp3.domain.services;

import com.renan.tp3.domain.interfaces.repositories.AvaliacaoFisicaMongoRepository;
import com.renan.tp3.domain.models.AvaliacaoFisica;
import com.renan.tp3.presentation.dtos.AvaliacaoFisicaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvaliacaoFisicaService {
    @Autowired
    private final AvaliacaoFisicaMongoRepository repository;

    public AvaliacaoFisicaService(AvaliacaoFisicaMongoRepository repository) {
        this.repository = repository;
    }
    
    public void cadastrar(AvaliacaoFisicaDto dto){
        var avalicaoFisica = new AvaliacaoFisica(dto.alunoId, dto.peso, dto.altura, dto.percentualGordura, dto.anotacoesMedica);
        repository.save(avalicaoFisica);
    }


    public List<AvaliacaoFisica> listarPorAluno(Long alunoId){
        return repository.findByAlunoId(alunoId);
    }
}
