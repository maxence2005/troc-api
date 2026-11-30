package fr.cours.troc_api.user;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository users;

    public UserService(UserRepository users) {
        this.users = users;
    }

    public List<User> findAll() {
        return users.findAll();
    }

    public User findById(Long id) {
        return users.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Utilisateur " + id + " introuvable"));
    }

    public User create(UserRequest request) {
        User user = new User();
        user.setName(request.name());
        return users.save(user);
    }

    public User update(Long id, UserRequest request) {
        User existing = findById(id);
        existing.setName(request.name());
        return users.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        users.deleteById(id);
    }
}