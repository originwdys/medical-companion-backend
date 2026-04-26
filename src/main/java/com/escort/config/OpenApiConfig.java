package com.escort.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    public static final String BEARER_SCHEME_NAME = "BearerAuth";

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info().title("Medical Companion API").version("v1"))
                .addSecurityItem(new SecurityRequirement().addList(BEARER_SCHEME_NAME))
                .components(new Components().addSecuritySchemes(BEARER_SCHEME_NAME,
                        new SecurityScheme()
                                .name("Authorization")
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }

    @Bean
    public OpenApiCustomizer defaultAuthHeaderCustomizer() {
        return openApi -> {
            if (openApi.getComponents() == null) {
                openApi.setComponents(new Components());
            }
            if (openApi.getComponents().getParameters() == null || !openApi.getComponents().getParameters().containsKey("AuthorizationHeader")) {
                Parameter authHeader = new Parameter()
                        .name("Authorization")
                        .in("header")
                        .required(false)
                        .schema(new StringSchema()._default("Bearer "));
                openApi.getComponents().addParameters("AuthorizationHeader", authHeader);
            }

            if (openApi.getPaths() != null) {
                openApi.getPaths().values().forEach(pathItem -> pathItem.readOperations().forEach(operation -> {
                    if (operation.getParameters() != null) {
                        boolean exists = operation.getParameters().stream().anyMatch(p -> p.get$ref() != null && p.get$ref().endsWith("/AuthorizationHeader"));
                        if (exists) {
                            return;
                        }
                    }
                    operation.addParametersItem(new Parameter().$ref("#/components/parameters/AuthorizationHeader"));
                }));
            }
        };
    }
}
