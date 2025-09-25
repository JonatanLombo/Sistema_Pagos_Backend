package com.sistemadepagos.sistema_pagos_backend;

import java.time.LocalDate;
import java.util.Random;
import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.sistemadepagos.sistema_pagos_backend.entities.estudiante;
import com.sistemadepagos.sistema_pagos_backend.entities.pago;
import com.sistemadepagos.sistema_pagos_backend.enums.TypePago;
import com.sistemadepagos.sistema_pagos_backend.enums.pagoStatus;
import com.sistemadepagos.sistema_pagos_backend.repository.estudianteRepository;
import com.sistemadepagos.sistema_pagos_backend.repository.pagoRepository;

@SpringBootApplication
public class SistemaPagosBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemaPagosBackendApplication.class, args);
			
	}

	@Bean
	CommandLineRunner commandLineRunner(estudianteRepository estudianteRepository, pagoRepository pagoRepository ){
		return args -> {
			// Guarda un estudiante en la base de datos al iniciar la aplicación
			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Camila")
			.apellido("Santos")
			.codigo("120")
			.programaId("Ingenieria de software")
			.build());

			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Catalina")
			.apellido("Ramirez")
			.codigo("130")
			.programaId("Ingenieria de software")
			.build());

			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Valentina")
			.apellido("Rincon")
			.codigo("140")
			.programaId("Ingenieria de sistemas")
			.build());

			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Juan")
			.apellido("Perez")
			.codigo("150")
			.programaId("Diseño digital")
			.build());

			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Andrea")
			.apellido("Jimenez")
			.codigo("160")
			.programaId("Ingenieria de sistemas")
			.build());

			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Johana")
			.apellido("Torres")
			.codigo("170")
			.programaId("Diseño digital")
			.build());

			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Camilo")
			.apellido("Corredor")
			.codigo("180")
			.programaId("Ingenieria de software")
			.build());

			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Antonio")
			.apellido("Lopez")
			.codigo("190")
			.programaId("Ingenieria de sistemas")
			.build());

			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Danna")
			.apellido("Remero")
			.codigo("200")
			.programaId("Ingenieria de software")
			.build());

			estudianteRepository.save(estudiante.builder()
			.id(UUID.randomUUID().toString())
			.nombre("Samanata")
			.apellido("Castillo")
			.codigo("210")
			.programaId("Ingenieria de software")
			.build());
			
			// Obtiene todos los valores posibles númerados en tipos de pago
			TypePago tiposPago[] = TypePago.values();
			//Se crea un objeto random para crear objetos aleatorios
			Random random = new Random();
			estudianteRepository.findAll().forEach(estudiante -> {
				for(int i =0; i<10; i++){
					int index = random.nextInt(tiposPago.length);

					pago Pago = pago.builder()
					.cantidad(1000 + (int) (Math.random()* 20000))
					.type(tiposPago[index])
					.status(pagoStatus.CREADO)
					.fecha(LocalDate.now())
					.estudiante(estudiante)
					.build();

					// Guardar el pago en base de datos
					pagoRepository.save(Pago);

				}
			});

		};
	}

}
