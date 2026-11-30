package fr.cours.troc_api.item;

import java.util.List;

public interface ItemRepository {
    List<Item> findAll();

    Item save(Item item);
}
