package br.com.mecaniQA.api.repositories;

import br.com.mecaniQA.api.models.Peca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PecaRepository extends JpaRepository<Peca, Long> {
    boolean existsByCodigoDeBarras(String codigoDeBarras);
}
