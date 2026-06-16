package com.renan.tp3.domain.services;

import com.renan.tp3.domain.interfaces.repositories.InstrutorRepository;
import com.renan.tp3.domain.interfaces.repositories.TreinoRepository;
import com.renan.tp3.domain.models.Treino;
import com.renan.tp3.presentation.dtos.TreinoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TreinoService {
    @Autowired
    private final TreinoRepository repository;
    @Autowired
    private final InstrutorRepository instrutorRepository;

    public TreinoService(TreinoRepository repository, InstrutorRepository instrutorRepository) {
        this.repository = repository;
        this.instrutorRepository = instrutorRepository;
    }

    public Treino cadastrar(TreinoDto dto){
        var instrutor = instrutorRepository.findById(dto.instrutorId).orElseThrow();

        var treino = new Treino(dto.identificador, dto.nome, dto.focoPrincipal, instrutor);
        repository.save(treino);

        return treino;
    }
}
