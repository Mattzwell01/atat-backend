package com.atat.gateway.config;

import com.atat.gateway.filtros.FiltroJwt;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class GatewayConfig implements WebMvcConfigurer {

    @Bean
    public RestClient clienteMonitoreo(@Value("${gateway.monitoreo-url}") String url) {
        return RestClient.builder().baseUrl(url).build();
    }

    @Bean
    public RestClient clienteIdentidad(@Value("${gateway.identidad-url}") String url) {
        return RestClient.builder().baseUrl(url).build();
    }

    @Bean
    public WebMvcConfigurer filtroRegistrado(FiltroJwt filtro) {
        return new WebMvcConfigurer() {
            @Override
            public void addInterceptors(InterceptorRegistry registro) {
                registro.addInterceptor(filtro).addPathPatterns("/api/**");
            }
        };
    }

    @Override
    public void addCorsMappings(CorsRegistry registro) {
        registro.addMapping("/api/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*");
    }
}
