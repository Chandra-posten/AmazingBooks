package com.amazingbooks.api_gateway_ms;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.core.annotation.Order;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.config.web.server.ServerHttpSecurity;

@Configuration
public class ResourceServerConfig {

    @Bean
    @Order(1)
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity httpSecurity) {
        httpSecurity.authorizeExchange(r -> r.anyExchange().authenticated());
        httpSecurity.oauth2ResourceServer(rs -> rs.jwt(j -> j.jwkSetUri("http://localhost:9000/oauth2/jwks")));
        return httpSecurity.build();
    }
}
