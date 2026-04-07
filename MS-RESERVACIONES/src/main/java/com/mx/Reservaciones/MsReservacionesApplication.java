package com.mx.Reservaciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

//Habilita el registro en Eureka
@EnableDiscoveryClient
//Habilita los clientes Feign para comunicacion con otros microservicios
@EnableFeignClients
@SpringBootApplication
public class MsReservacionesApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsReservacionesApplication.class, args);
	}

}
