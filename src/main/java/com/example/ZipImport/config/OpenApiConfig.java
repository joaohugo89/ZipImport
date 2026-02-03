package com.example.ZipImport.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI zipImportApi() {
        return new OpenAPI()
            .info(new Info()
                .title("Zip Import API")
                .description("Importação de dados do LinkedIn via ZIP")
                .version("1.0.0"));
    }
}
