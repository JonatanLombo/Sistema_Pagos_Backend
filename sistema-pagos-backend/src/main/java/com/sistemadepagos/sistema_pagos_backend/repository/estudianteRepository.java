package com.sistemadepagos.sistema_pagos_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemadepagos.sistema_pagos_backend.entities.estudiante;

@Repository
public interface estudianteRepository extends JpaRepository <estudiante, String>{

    //Metodo que busque estudiante por su identificador unico
    estudiante findByCodigo(String codigo);
    
    //Metodo personalizado que muestra lista de estudiantes que pertenecen a un programa en especifico
    List<estudiante> findByProgramaId(String programaId);


}
