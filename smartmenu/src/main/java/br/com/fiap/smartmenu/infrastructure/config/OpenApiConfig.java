package br.com.fiap.smartmenu.infrastructure.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        String securitySchemeName = "bearerAuth";
        return new OpenAPI()
                .info(new Info()
                        .title("SmartMenu API")
                        .version("1.0")
                        .description(
                                """
                                Sistema de gestão operacional para restaurantes
                                utilizando QR Code para pedidos, controle de mesas,
                                comandas, cardápio e gerenciamento financeiro.""")
                        .contact(new Contact()
                                .name("Erick Alan Oliveira Moura")
                                .email("zackfrost68@gmail.com")
                        )
                )
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components( new Components()
                        .addSecuritySchemes(securitySchemeName,
                                            new SecurityScheme()
                                                    .name(securitySchemeName)
                                                    .type(SecurityScheme.Type.HTTP)
                                                    .scheme("bearer")
                                                    .bearerFormat("JWT")
                        )
                );
    }
}
