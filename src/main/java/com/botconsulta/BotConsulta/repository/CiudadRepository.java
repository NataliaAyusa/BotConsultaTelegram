package com.botconsulta.BotConsulta.repository;
import com.botconsulta.BotConsulta.model.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CiudadRepository extends JpaRepository<Ciudad, Long> {
    Optional<Ciudad> findByNombreCiudad(String nombreCiudad);
}