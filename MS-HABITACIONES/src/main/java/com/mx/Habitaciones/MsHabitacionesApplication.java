package com.mx.Habitaciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
//Habilita el registro automatico en Eureka
@EnableDiscoveryClient
public class MsHabitacionesApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsHabitacionesApplication.class, args);
	}

}
