package com.renan.tp3.domain.services;

import com.renan.tp3.domain.interfaces.repositories.AlunoRepository;
import com.renan.tp3.domain.interfaces.repositories.AlunoTreinoRepository;
import com.renan.tp3.domain.models.Aluno;
import com.renan.tp3.domain.models.Ranking;
import com.renan.tp3.presentation.dtos.AlunoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {
    @Autowired
    private final AlunoRepository repository;
    @Autowired
    private final AlunoTreinoRepository alunoTreinoRepository;

    public AlunoService(AlunoRepository repository, AlunoTreinoRepository alunoTreinoRepository) {
        this.repository = repository;
        this.alunoTreinoRepository = alunoTreinoRepository;
    }

    public Aluno cadastrar(AlunoDto dto){
        var aluno = new Aluno(dto.nome, dto.email, dto.dataNascimento);
        aluno.setAtivo(true);
        repository.save(aluno);
        return aluno;
    }

    public List<Aluno> listarAtivos() {
        var ativos = repository.findByAtivo(true);
        return ativos;
    }

    public List<Ranking> ranking() {
        return alunoTreinoRepository.contarTreinosConcluidosPorAluno("CONCLUIDO");
    }
}
