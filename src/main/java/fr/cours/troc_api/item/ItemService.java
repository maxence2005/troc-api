package fr.cours.troc_api.item;

import fr.cours.troc_api.common.BadRequestException;
import fr.cours.troc_api.common.NotFoundException;
import fr.cours.troc_api.user.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    private final ItemRepository items;
    private final UserRepository users;

    public ItemService(ItemRepository items, UserRepository users) {
        this.items = items;
        this.users = users;
    }

    public List<Item> findAll(Long ownerId) {
        if (ownerId != null) {
            return items.findByOwnerId(ownerId);
        }
        return items.findAll();
    }

    public Item findById(Long id) {
        return items.findById(id)
                .orElseThrow(() -> new NotFoundException("Objet " + id + " introuvable"));
    }

    public Item create(ItemRequest request) {
        validate(request);
        Item item = new Item();
        item.setName(request.name());
        item.setQuantity(request.quantity());
        item.setOwnerId(request.ownerId());
        return items.save(item);
    }

    public Item update(Long id, ItemRequest request) {
        Item existing = findById(id);
        validate(request);
        existing.setName(request.name());
        existing.setQuantity(request.quantity());
        existing.setOwnerId(request.ownerId());
        return items.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        items.deleteById(id);
    }

    private void validate(ItemRequest request) {
        if (request.quantity() <= 0) {
            throw new BadRequestException("La quantité doit être strictement positive");
        }
        if (request.ownerId() == null || users.findById(request.ownerId()).isEmpty()) {
            throw new NotFoundException("Propriétaire " + request.ownerId() + " introuvable");
        }
    }
}
