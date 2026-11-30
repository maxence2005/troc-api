package fr.cours.troc_api.security;

public record TokenResponse(String token, long expiresIn) {
}
