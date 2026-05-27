package com.techmahindra.countriescities.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Countries & Cities API")
                        .version("1.0.0")
                        .description("Countries and Cities Tech Mahindra")
                        .contact(new Contact()
                                .name("Ivan Fernandez")
                                .email("ifg1202@gmail.com")));
    }
}
