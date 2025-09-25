package com.sistemadepagos.sistema_pagos_backend.entities;

import java.time.LocalDate;

import com.sistemadepagos.sistema_pagos_backend.enums.TypePago;
import com.sistemadepagos.sistema_pagos_backend.enums.pagoStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor

public class pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate fecha;
    private double cantidad;
    private TypePago type;
    private pagoStatus status;
    private String file;
    
    @ManyToOne
    private estudiante estudiante;


}
