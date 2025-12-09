package com.botgestion.BotGestion.repository;
import com.botgestion.BotGestion.model.Profesional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProfesionalRepository extends JpaRepository<Profesional, Long> {

    List<Profesional> findByOficio_NombreOficioContainingIgnoreCase(String oficio);

    List<Profesional> findByCiudad_NombreCiudadContainingIgnoreCase(String ciudad);

    List<Profesional> findByOficio_NombreOficioContainingIgnoreCaseAndCiudad_NombreCiudadContainingIgnoreCase(
            String oficio, String ciudad);
}
