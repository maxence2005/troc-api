package fr.cours.troc_api.security;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("troc.jwt")
public record JwtProperties(String secret, Duration ttl) {
}
