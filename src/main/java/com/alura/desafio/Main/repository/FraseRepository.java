package com.alura.desafio.Main.repository;

import com.alura.desafio.Main.model.Frase;
import com.alura.desafio.Main.services.FraseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FraseRepository extends JpaRepository<Frase, Long> {


    @Query("""
    SELECT f
    FROM Frase f
    ORDER BY function('RAND')
    LIMIT 1
""")
    Frase buscaFraseAleatoria();

}
