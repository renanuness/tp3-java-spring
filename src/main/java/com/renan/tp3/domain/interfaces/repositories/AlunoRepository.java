package com.renan.tp3.domain.interfaces.repositories;

import com.renan.tp3.domain.models.Aluno;
import com.renan.tp3.domain.models.Instrutor;
import com.renan.tp3.domain.models.Treino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    List<Aluno> findByAtivo(boolean ativo);
//    @Query("se")
//    List<Aluno>
}


