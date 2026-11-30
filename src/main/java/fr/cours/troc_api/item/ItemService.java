package fr.cours.troc_api.item;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemService {

    private final ItemRepository items;

    public ItemService(ItemRepository items) {
        this.items = items;
    }

    public List<Item> findAll() {
        return items.findAll();
    }

    public Item create(Item item) {
        return items.save(item);
    }
}
