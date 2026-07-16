package com.toyota.connected.platform.u000000000.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI metadata configuration for Swagger UI.
 *
 * @author Sebastian
 */
@Configuration
public class OpenApiConfiguration {

    /**
     * Creates the OpenAPI document metadata.
     *
     * @return OpenAPI configuration
     */
    @Bean
    public OpenAPI toyotaConnectedServicesOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Toyota Connected Services Platform API")
                        .description("RESTful API for vehicle subscriptions and assistance requests.")
                        .version("1.0.0"));
    }
}
