package fr.cours.troc_api.user;

public record UserResponse(Long id, String name, String username) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getUsername());
    }
}
