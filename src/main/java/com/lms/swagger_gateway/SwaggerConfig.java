package com.lms.swagger_gateway;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

  /*  @Bean
    public GroupedOpenApi libraryServiceApi() {
        return GroupedOpenApi.builder()
                .group("library-service")
                .pathsToMatch("/library-service/**")
                .build();
    }*/
    @Bean
    public GroupedOpenApi userServiceApi() {
        return GroupedOpenApi.builder()
                .group("user-service")
                .pathsToMatch("/user-service/**")
                .build();
    }
   /* @Bean
    public GroupedOpenApi orderServiceApi() {
        return GroupedOpenApi.builder()
                .group("order-service")
                .pathsToMatch("/order-service/**")
                .build();
    }

    @Bean
    public GroupedOpenApi inventoryServiceApi() {
        return GroupedOpenApi.builder()
                .group("inventory-service")
                .pathsToMatch("/inventory-service/**")
                .build();
    }*/


}
