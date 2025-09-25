package com.sistemadepagos.sistema_pagos_backend.entities;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor

public class estudiante {

    @Id // Indicar la key principal
    private String id;
    private String nombre;
    private String apellido;
    
    @Column(unique = true)
    private String codigo;

    private String programaId;
    private String foto;

}
