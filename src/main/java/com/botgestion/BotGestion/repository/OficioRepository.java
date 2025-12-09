package com.botgestion.BotGestion.repository;
import com.botgestion.BotGestion.model.Oficio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface OficioRepository extends JpaRepository<Oficio, Long> {

    Optional<Oficio> findByNombreOficio(String nombreOficio);
}