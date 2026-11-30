package fr.cours.troc_api.user;

import java.util.List;
import java.util.Objects;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository users, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> findAll() {
        return users.findAll();
    }

    public User findById(Long id) {
        return users.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Utilisateur " + id + " introuvable"));
    }

    public User create(RegisterRequest request) {
        if (request.name() == null || request.name().isBlank()
                || request.username() == null || request.username().isBlank()
                || request.password() == null || request.password().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Nom, identifiant et mot de passe obligatoires");
        }
        if (users.findByUsername(request.username()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "L'identifiant " + request.username() + " est déjà utilisé");
        }
        User user = new User();
        user.setName(request.name());
        user.setUsername(request.username());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        return users.save(user);
    }

    public User update(Long id, UserRequest request, Long currentUserId) {
        checkOwnAccount(id, currentUserId);
        User existing = findById(id);
        existing.setName(request.name());
        return users.save(existing);
    }

    public void delete(Long id, Long currentUserId) {
        checkOwnAccount(id, currentUserId);
        findById(id);
        users.deleteById(id);
    }

    private void checkOwnAccount(Long targetId, Long currentUserId) {
        // On vérifie 403 avant 404 : renvoyer 404 sur DELETE /users/42 révélerait à un attaquant
        // quels identifiants de compte existent ou non dans l'application.
        if (!Objects.equals(targetId, currentUserId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Vous ne pouvez agir que sur votre propre compte");
        }
    }
}
