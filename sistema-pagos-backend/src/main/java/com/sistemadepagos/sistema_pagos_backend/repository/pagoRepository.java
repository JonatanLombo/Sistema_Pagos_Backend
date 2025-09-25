package com.sistemadepagos.sistema_pagos_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemadepagos.sistema_pagos_backend.entities.pago;
import com.sistemadepagos.sistema_pagos_backend.enums.TypePago;
import com.sistemadepagos.sistema_pagos_backend.enums.pagoStatus;

@Repository
public interface pagoRepository extends JpaRepository <pago, Long>{

    //Metodo personalizado para buscar pagos por un estudiante especifico
    List<pago> findByEstudianteCodigo(String codigo);

    //Metodo personalizado para buscar pagos por su estado CREADO, VALIDADO, RECHAZADO
    List<pago> findByStatus(pagoStatus status);

     //Metodo personalizado para buscar pagos por su tipo EFECTIVO, CHEQUE, TRANSFERENCIA, DEPOSITO
     List<pago> findByType(TypePago type);


}
