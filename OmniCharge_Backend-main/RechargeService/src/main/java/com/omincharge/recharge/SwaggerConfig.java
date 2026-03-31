package com.omincharge.recharge;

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
    public OpenAPI rechargeServiceOpenAPI() {
        return new OpenAPI()
                .servers(List.of(new Server()
                        .url(publicBaseUrl)
                        .description("API Gateway route")))
                .info(new Info()
                        .title("Recharge Service API")
                        .description("OmniCharge - Mobile recharge initiation and tracking")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("OmniCharge Team")
                                .email("support@omnicharge.com")));
    }
}
