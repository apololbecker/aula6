package com.exemplo.contatosapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Contatos")
                        .version("1.0.0")
                        .description("Sistema de Cadastro de Contatos Pessoais com Spring Data JPA")
                        .contact(new Contact()
                                .name("Trabalho de Java — Spring Data JPA")
                                .email("aluno@faculdade.com")
                        )
                );
    }
}
