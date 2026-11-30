package fr.cours.troc_api.item;

import java.util.List;
import java.util.Optional;

public interface ItemRepository {
    List<Item> findAll();

    List<Item> findByOwnerId(Long ownerId);

    Optional<Item> findById(Long id);

    Item save(Item item);

    void deleteById(Long id);

    long countByOwnerId(Long ownerId);
}
