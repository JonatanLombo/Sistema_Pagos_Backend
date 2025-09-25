package com.sistemadepagos.sistema_pagos_backend.web;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.sistemadepagos.sistema_pagos_backend.entities.estudiante;
import com.sistemadepagos.sistema_pagos_backend.entities.pago;
import com.sistemadepagos.sistema_pagos_backend.enums.TypePago;
import com.sistemadepagos.sistema_pagos_backend.enums.pagoStatus;
import com.sistemadepagos.sistema_pagos_backend.repository.estudianteRepository;
import com.sistemadepagos.sistema_pagos_backend.repository.pagoRepository;
import com.sistemadepagos.sistema_pagos_backend.services.pagoService;

@RestController
@CrossOrigin("*")

public class pagoController {
 
    @Autowired
    private estudianteRepository estudianteRepository;

    @Autowired
    private pagoRepository pagoRepository;

    @Autowired
    private pagoService pagoService;
    
    @GetMapping("/estudiantes")
    public List<estudiante> listarEstudiantes(){
        return estudianteRepository.findAll();
    }

    @GetMapping("/estudiantes/{codigo}")
    public estudiante listarEstudiantePorCodigo(@PathVariable String codigo){
        return estudianteRepository.findByCodigo(codigo);
    }

    @GetMapping("/estudiantesPorPrograma")
    public List<estudiante> listarEstudiantesPorPrograma(@RequestParam String programaId){
        return estudianteRepository.findByProgramaId(programaId);
    }

    @GetMapping("/pagos")
    public List<pago> listarPagos(){
        return pagoRepository.findAll();
    }

    @GetMapping("/pago/{id}")
    public pago listarPagoPorCodigo(@PathVariable Long id){
        return pagoRepository.findById(id).get();
    }

    @GetMapping("/estudiantes/{codigo}/pagos")
    public List<pago> listarPagosPorCodigoEstudiante(@PathVariable String codigo){
        return pagoRepository.findAll();
    }

    @GetMapping("/pagosPorStatus")
    public List<pago> listarPagosPorStatus(@RequestParam pagoStatus pagoStatus){
        return pagoRepository.findByStatus(pagoStatus);
    }

    @GetMapping("/pagos/porTipo")
    public List<pago> listarPagosPorType(@RequestParam TypePago typePago){
        return pagoRepository.findByType(typePago);
    }

    @PutMapping("pagos/{pagoId}/actualizarPago")
    public pago actualizarStatusPago(@RequestParam pagoStatus status, @PathVariable Long pagoId){
        return pagoService.actualizarPagoStatus(status, pagoId);
    }

    @PostMapping(path = "/pagos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public pago guardarPago(
        @RequestParam("file") MultipartFile file,
        double cantidad,
        TypePago typePago,
        LocalDate date,
        String codigoEstudiante) throws IOException{
            return pagoService.savePago(file, cantidad, typePago, date, codigoEstudiante);
        }
    

    @GetMapping(value = "/pagoFile/{pagoId}", produces = MediaType.APPLICATION_PDF_VALUE)    
    public byte[] listarArchivoPorId(@PathVariable Long pagoId) throws IOException{
        return pagoService.getArchivoId(null, pagoId);
    }

}
