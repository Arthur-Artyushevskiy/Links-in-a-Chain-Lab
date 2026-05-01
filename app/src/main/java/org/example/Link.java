package org.example;

public class Link <T> {
    private T material;

    Link(T material) {
        this.material = material;
    }

    T getMaterial() {
        return this.material;
    }
}
