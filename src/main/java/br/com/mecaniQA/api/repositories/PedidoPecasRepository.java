package br.com.mecaniQA.api.repositories;

import br.com.mecaniQA.api.models.PedidoPecas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoPecasRepository extends JpaRepository<PedidoPecas, Long> {
}
