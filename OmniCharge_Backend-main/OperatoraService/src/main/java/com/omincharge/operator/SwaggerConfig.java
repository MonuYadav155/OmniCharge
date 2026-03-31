package com.omincharge.operator;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Value("${app.public-base-url:http://localhost:8080}")
    private String publicBaseUrl;

    @Bean
    public OpenAPI operatorServiceOpenAPI() {
        return new OpenAPI()
                .servers(List.of(new Server()
                        .url(publicBaseUrl)
                        .description("API Gateway route")))
                .info(new Info()
                        .title("Operator Service API")
                        .description("OmniCharge - Telecom operators and recharge plans management")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("OmniCharge Team")
                                .email("support@omnicharge.com")));
    }
}
