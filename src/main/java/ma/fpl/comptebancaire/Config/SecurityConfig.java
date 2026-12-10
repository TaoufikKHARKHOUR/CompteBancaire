package ma.fpl.comptebancaire.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // a. Ajout, modification, suppression : ADMIN uniquement
                        .requestMatchers(HttpMethod.POST, "/comptes").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/comptes/{id}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/comptes/{id}").hasRole("ADMIN")
                        // d. Récupération de tous les comptes : ADMIN uniquement
                        .requestMatchers(HttpMethod.GET, "/comptes").hasRole("ADMIN")
                        // b. Récupération par ID : tout utilisateur authentifié
                        .requestMatchers(HttpMethod.GET, "/comptes/{id}").authenticated()
                        // c. Crédit et débit : tout utilisateur authentifié
                        .requestMatchers(HttpMethod.PUT, "/comptes/{id}/crediter", "/comptes/{id}/debiter").authenticated()
                        .anyRequest().authenticated())
                .oauth2ResourceServer(o -> o
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())))
                .build();
    }
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter authoritiesConverter = new JwtGrantedAuthoritiesConverter();
        authoritiesConverter.setAuthorityPrefix("ROLE_");

        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);
        return converter;
    }
}