package com.appserviciotecnico.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Solicitudes - Servicio Técnico PS4/PS5")
                        .version("1.0.0")
                        .description("API REST para gestionar solicitudes de soporte técnico de consolas PlayStation")
                        .contact(new Contact()
                                .name("Equipo App Servicio Técnico")
                                .url("https://github.com/sheloarkham/App_servicio_tecnico_backend")));
    }
}

