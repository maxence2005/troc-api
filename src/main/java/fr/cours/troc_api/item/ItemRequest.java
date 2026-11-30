package fr.cours.troc_api.item;

public record ItemRequest(String name, int quantity, Long ownerId) {
}
