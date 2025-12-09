package com.botconsulta.BotConsulta.repository;
import com.botconsulta.BotConsulta.model.Profesional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProfesionalRepository extends JpaRepository<Profesional, Long> {

    @Query("SELECT p FROM Profesional p WHERE lower(p.oficio.nombreOficio) LIKE lower(concat('%', :oficio, '%'))")
    List<Profesional> findByOficioQuery(@Param("oficio") String oficio);

    @Query("SELECT p FROM Profesional p WHERE lower(p.ciudad.nombreCiudad) LIKE lower(concat('%', :ciudad, '%'))")
    List<Profesional> findByCiudadQuery(@Param("ciudad") String ciudad);

    @Query("SELECT p FROM Profesional p WHERE lower(p.oficio.nombreOficio) LIKE lower(concat('%', :oficio, '%')) AND lower(p.ciudad.nombreCiudad) LIKE lower(concat('%', :ciudad, '%'))")
    List<Profesional> findByOficioAndCiudadQuery(@Param("oficio") String oficio, @Param("ciudad") String ciudad);
}