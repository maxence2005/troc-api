package fr.cours.troc_api.item;

import fr.cours.troc_api.user.UserRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ItemService {

    private final ItemRepository items;
    private final UserRepository users;
    private final ItemProperties props;

    public ItemService(ItemRepository items, UserRepository users, ItemProperties props) {
        this.items = items;
        this.users = users;
        this.props = props;
    }

    public List<Item> findAll(Long ownerId) {
        if (ownerId != null) {
            return items.findByOwnerId(ownerId);
        }
        return items.findAll();
    }

    public Item findById(Long id) {
        return items.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Objet " + id + " introuvable"));
    }

    public Item create(ItemRequest request) {
        validate(request);
        if (items.countByOwnerId(request.ownerId()) >= props.maxPerUser()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "L'utilisateur " + request.ownerId() + " a déjà atteint le nombre maximum d'objets autorisés");
        }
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
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La quantité doit être strictement positive");
        }
        if (request.ownerId() == null || users.findById(request.ownerId()).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Propriétaire " + request.ownerId() + " introuvable");
        }
    }
}
