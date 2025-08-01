package pe.edu.vallegrande.ms_infraestructura.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .openapi("3.0.1")  // Especificar explícitamente la versión OpenAPI
                .info(new Info()
                        .title("API Vallegrande Infraestructura")
                        .version("1.0.0")
                        .description("Documentación de la API para el microservicio de infraestructura de Vallegrande")
                        .contact(new Contact()
                                .name("Vallegrande")
                                .email("soporte@vallegrande.edu.pe")));
    }
}
