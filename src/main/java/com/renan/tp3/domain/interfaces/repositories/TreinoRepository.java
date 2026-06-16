package com.renan.tp3.domain.interfaces.repositories;

import com.renan.tp3.domain.models.Treino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TreinoRepository extends JpaRepository<Treino, Long> {
}
