package fr.cours.troc_api.user;

import java.util.List;

public interface UserRepository {
    List<User> findAll();

    User save(User user);

    User findById(Long id);
}
