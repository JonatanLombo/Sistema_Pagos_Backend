package com.sistemadepagos.sistema_pagos_backend.dtos;

import java.time.LocalDate;

import com.sistemadepagos.sistema_pagos_backend.enums.TypePago;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor

public class newPago {
    
    private double cantidad;
    private TypePago typePago;
    private LocalDate date;
    private String codigoEstudiante;


}
