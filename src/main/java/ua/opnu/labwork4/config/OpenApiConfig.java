package ua.opnu.labwork4.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Система управління онлайн-магазином")
                        .version("1.0.0")
                        .description("Backend-сервіс для управління клієнтами, товарами, замовленнями та категоріями. " +
                                "Система реалізована на Spring Boot, Spring Data JPA та PostgreSQL.")
                        .contact(new Contact()
                                .name("Кафедра комп'ютерних систем ОНУ")
                                .email("romacretsou@gmail.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://springdoc.org"))
                );
    }
}