package fr.cours.troc_api.item;

import java.util.List;

public class Item {
    private Long id;
    private String name;
    private int quantity;
    private Long ownerId;

    public Item() {
    }

    public Item(Long id, String name, int quantity, Long ownerId) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.ownerId = ownerId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }
}