package com.renan.tp3.domain.interfaces.repositories;

import com.renan.tp3.domain.models.AlunoTreino;
import com.renan.tp3.domain.models.Ranking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoTreinoRepository extends JpaRepository<AlunoTreino, Long> {

    List<AlunoTreino> findByAlunoId(Long alunoId);
    List<AlunoTreino> findByTreinoId(Long treinoId);

    @Query("SELECT new com.renan.tp3.domain.models.Ranking(a.nome, COUNT(at))" +
            "FROM AlunoTreino at " +
            "JOIN at.aluno a " +
            "WHERE at.statusConclusao = :status " +
            "GROUP BY a.nome " +
            "ORDER BY COUNT(at) DESC")
    List<Ranking> contarTreinosConcluidosPorAluno(@Param("status") String status);
}