package com.botconsulta.BotConsulta.repository;
import com.botconsulta.BotConsulta.model.Oficio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface OficioRepository extends JpaRepository<Oficio, Long> {
    Optional<Oficio> findByNombreOficio(String nombreOficio);
}