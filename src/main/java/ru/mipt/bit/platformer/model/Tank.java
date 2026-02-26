package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;

import static com.badlogic.gdx.math.MathUtils.isEqual;
import static ru.mipt.bit.platformer.util.GdxGameUtils.continueProgress;

public class Tank {
    private static final int DEFAULT_HEALTH = 100;

    private final GridPoint2 coordinates;
    private final GridPoint2 destinationCoordinates;
    private final int maxHealth;
    private int health;

    private float movementProgress = 1f;
    private Direction direction = Direction.RIGHT;

    public Tank(GridPoint2 initialCoordinates) {
        this(initialCoordinates, DEFAULT_HEALTH);
    }

    public Tank(GridPoint2 initialCoordinates, int health) {
        coordinates = new GridPoint2(initialCoordinates);
        destinationCoordinates = new GridPoint2(initialCoordinates);
        this.maxHealth = health;
        this.health = health;
    }

    public GridPoint2 coordinates() {
        return new GridPoint2(coordinates);
    }

    public GridPoint2 destinationCoordinates() {
        return new GridPoint2(destinationCoordinates);
    }

    public float movementProgress() {
        return movementProgress;
    }

    public Direction direction() {
        return direction;
    }

    public int health() {
        return health;
    }

    public int maxHealth() {
        return maxHealth;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void applyDamage(int damage) {
        health = Math.max(0, health - Math.max(0, damage));
    }

    public void tryStartMove(Direction direction, MovementEnvironment movementEnvironment) {
        if (!isEqual(movementProgress, 1f)) {
            return;
        }
        GridPoint2 next = direction.next(coordinates);
        if (movementEnvironment.isInside(next) && !movementEnvironment.isBlocked(next)) {
            destinationCoordinates.set(next);
            movementProgress = 0f;
        }
        this.direction = direction;
    }

    public void update(float deltaTime, float movementSpeed) {
        movementProgress = continueProgress(movementProgress, deltaTime, movementSpeed);
        if (isEqual(movementProgress, 1f)) {
            coordinates.set(destinationCoordinates);
        }
    }
}
