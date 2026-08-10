package com.hackaboss.gestionpedidos.configs;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OpenApiConfig {
 @Bean public OpenAPI docConfig(){ return new OpenAPI().info(new Info().title("Documentación API REST Gestión de Pedidos").version("0.0.1").description("API REST para gestionar terminales, categorías, productos y pedidos.").contact(new Contact().name("HACKABOSS").email("soporte@hackaboss.com"))); }
}
