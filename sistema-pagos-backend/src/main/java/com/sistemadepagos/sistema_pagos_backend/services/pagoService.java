package com.sistemadepagos.sistema_pagos_backend.services;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.sistemadepagos.sistema_pagos_backend.entities.estudiante;
import com.sistemadepagos.sistema_pagos_backend.entities.pago;
import com.sistemadepagos.sistema_pagos_backend.enums.TypePago;
import com.sistemadepagos.sistema_pagos_backend.enums.pagoStatus;
import com.sistemadepagos.sistema_pagos_backend.repository.estudianteRepository;
import com.sistemadepagos.sistema_pagos_backend.repository.pagoRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional //Asegura que los metodos de la clase se ejecutan dentro de una transacción


public class pagoService {

    @Autowired
    //Inyección de dependencias pagoRepositoy para interactuar con la base de datos de pagos
    private pagoRepository pagoRepository; 

    //Inyección de dependencias estuandianteRepositoy para obtener información de los estudiantes desde la base de datos
    @Autowired
    private estudianteRepository estudianteRepository;

    /* 
     * Metodo para guardar pago en base de datos y almacenar un archivo PDF en el servidor
     * @param file: archivo PDF que se sube al servidor
     * @param cantidad: monto del pago realizado
     * @param type: tipo de pago EFECTIVO, CHEQUE, TRANSFERENCIA, DEPOSITO
     * @param date: fecha en la que se realiza el pago
     * @param codigoEstudiante: codigo del estudiante que realiza el pago
     * @return: objeto del pago guardado en la base de datos
     * @throws IOExepction: exepción lanzada si ocurre un error al manejar el file PDF
     */

    public pago savePago(MultipartFile file, double cantidad, TypePago type, LocalDate date, String codigoEstudiante) 
    throws IOException {

        /*
         * Construcción de ruta donde se guarda el archivo dentro del sistema
         * System.getProperty("user.home"): obtiene la ruta del directorio personal del usuario del actual sistema operativo
         * Paths.get: construir una ruta dentro del directorio personal en la carpeta "enset-data/pagos"
         */

        Path folderPath = Paths.get(System.getProperty("user.home"), "enset-data", "pagos");

        // Verifica que la carpeta exista, de lo contratio se debe crear
        if(!Files.exists(folderPath)){
            Files.createDirectories(folderPath);
        }

        // Generación de nombre unico para el archvo utilizando UUID (identificador unico universal)
        String fileName = UUID.randomUUID().toString();

        //Contrucción de la ruta del archivo agregando la extención .PDF
        Path filePath = Paths.get(System.getProperty("user.home"), "enset-data", "pagos", fileName + ".pdf");

        // Guardar el archivo recibido en la ubicación especificada dentro del sistema de archivos
        Files.copy(file.getInputStream(), filePath);

        //Busqueda del estudiante que realiza el pago con su codigo
        estudiante estudiante = estudianteRepository.findByCodigo(codigoEstudiante);

        //Creación de nuevo objeto pago utilizando el patron de diseño builder
        pago Pago = pago.builder()
        .type(type)
        .status(pagoStatus.CREADO) // Estado inicial del pago
        .fecha(date)
        .estudiante(estudiante)
        .cantidad(cantidad)
        .file(filePath.toUri().toString()) // Ruta del archivo PDF almacenado
        .build(); // Contrucción final del objeto pago

        return pagoRepository.save(Pago);
    }

    public byte[] getArchivoId(pagoStatus status, Long pagoId) throws IOException{
        pago pago = pagoRepository.findById(pagoId).get();
        /*
         * pago.getFile: Obtiene la URI del archivo guardado como una cadena de texto
         * URI.create: Convierte la cadena de texto en un objeto URI
         * Path.of: Convierte la URI en un path para poder acceder al archivo
         * Files.readAllBytes: Lee el contenido del archivo y lo retorna en un array
         */
    
    return Files.readAllBytes(Path.of(URI.create(pago.getFile())));            

    }

    public pago actualizarPagoStatus(pagoStatus status, long id){

        // Busqueda de objeto pago en la base de datos por su ID    
        pago pago = pagoRepository.findById(id).get();

        // Actualización de estado de pago en base de datos (Validado o rechazado)
        pago.setStatus(status);

        // Guarda objeto actualizado en la base de datos y se devuelve
        return pagoRepository.save(pago);

    }
    
    
}
