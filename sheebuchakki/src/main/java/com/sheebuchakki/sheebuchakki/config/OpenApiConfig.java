package com.sheebuchakki.sheebuchakki.config;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@SecurityScheme(
        name = "Bearer Authentication",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class OpenApiConfig {

    @Bean
    public OpenAPI sheebuChakkiOpenAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("SheebuChakki API")

                        .version("1.0")

                        .description(
                                "Backend APIs for SheebuChakki Order Management System"
                        )

                        .contact(

                                new Contact()

                                        .name("Pushpey")
                                        .email("pushpey@example.com")
                        ));
    }
}