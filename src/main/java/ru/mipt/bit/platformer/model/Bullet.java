package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;

public class Bullet {
    private final Tank owner;
    private final Direction direction;
    private final int damage;
    private GridPoint2 coordinates;

    public Bullet(Tank owner, GridPoint2 coordinates, Direction direction, int damage) {
        this.owner = owner;
        this.coordinates = new GridPoint2(coordinates);
        this.direction = direction;
        this.damage = damage;
    }

    public Tank owner() {
        return owner;
    }

    public GridPoint2 coordinates() {
        return new GridPoint2(coordinates);
    }

    public void setCoordinates(GridPoint2 coordinates) {
        this.coordinates = new GridPoint2(coordinates);
    }

    public Direction direction() {
        return direction;
    }

    public int damage() {
        return damage;
    }
}
