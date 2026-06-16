package com.renan.tp3.domain.interfaces.repositories;

import com.renan.tp3.domain.models.Aluno;
import com.renan.tp3.domain.models.Instrutor;
import com.renan.tp3.domain.models.Plano;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstrutorRepository extends JpaRepository<Instrutor, Long> {
}

