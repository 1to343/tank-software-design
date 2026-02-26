package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.observer.GameWorldObserver;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class GameWorld {
    private static final int DEFAULT_BULLET_DAMAGE = 34;

    private final GameField gameField;
    private final Tank playerTank;
    private final List<Tank> enemyTanks;
    private final List<Tank> allTanks;
    private final List<Bullet> bullets = new ArrayList<>();
    private final List<GameWorldObserver> observers = new ArrayList<>();

    public GameWorld(GameField gameField, Tank playerTank, Collection<Tank> enemyTanks) {
        this.gameField = gameField;
        this.playerTank = playerTank;
        this.enemyTanks = new ArrayList<>(enemyTanks);
        this.allTanks = new ArrayList<>();
        this.allTanks.add(playerTank);
        this.allTanks.addAll(this.enemyTanks);
    }

    public void addObserver(GameWorldObserver observer) {
        observers.add(observer);
        for (Obstacle obstacle : gameField.obstacles()) {
            observer.onObjectAdded(obstacle);
        }
        for (Tank tank : allTanks) {
            observer.onObjectAdded(tank);
        }
        for (Bullet bullet : bullets) {
            observer.onObjectAdded(bullet);
        }
    }

    public GameField gameField() {
        return gameField;
    }

    public Tank playerTank() {
        return playerTank;
    }

    public List<Tank> enemyTanks() {
        return Collections.unmodifiableList(enemyTanks);
    }

    public List<Tank> allTanks() {
        return Collections.unmodifiableList(allTanks);
    }

    public List<Bullet> bullets() {
        return Collections.unmodifiableList(bullets);
    }

    public void tick(float deltaTime, float movementSpeed) {
        for (Tank tank : allTanks) {
            tank.update(deltaTime, movementSpeed);
        }
        updateBullets();
    }

    public void shoot(Tank shooter) {
        if (!shooter.tryConsumeShot()) {
            return;
        }
        GridPoint2 spawnCell = shooter.direction().next(shooter.coordinates());
        if (!gameField.isInside(spawnCell)) {
            return;
        }
        if (gameField.isBlocked(spawnCell)) {
            return;
        }

        Tank adjacentTarget = findTankAt(spawnCell, shooter);
        if (adjacentTarget != null) {
            damageTank(adjacentTarget, DEFAULT_BULLET_DAMAGE);
            return;
        }

        Bullet adjacentBullet = findBulletAt(spawnCell, null);
        if (adjacentBullet != null) {
            removeBullet(adjacentBullet);
            return;
        }

        addBullet(new Bullet(shooter, spawnCell, shooter.direction(), DEFAULT_BULLET_DAMAGE));
    }

    private void updateBullets() {
        List<Bullet> snapshot = new ArrayList<>(bullets);
        List<Bullet> toRemove = new ArrayList<>();
        for (Bullet bullet : snapshot) {
            if (!bullets.contains(bullet)) {
                continue;
            }
            GridPoint2 next = bullet.direction().next(bullet.coordinates());
            if (!gameField.isInside(next) || gameField.isBlocked(next)) {
                toRemove.add(bullet);
                continue;
            }

            Tank tankHit = findTankAt(next, bullet.owner());
            if (tankHit != null) {
                damageTank(tankHit, bullet.damage());
                toRemove.add(bullet);
                continue;
            }

            Bullet otherBullet = findBulletAt(next, bullet);
            if (otherBullet != null) {
                toRemove.add(bullet);
                toRemove.add(otherBullet);
                continue;
            }

            bullet.setCoordinates(next);
        }

        for (Bullet bullet : toRemove) {
            removeBullet(bullet);
        }
    }

    private Tank findTankAt(GridPoint2 coordinates, Tank except) {
        for (Tank tank : allTanks) {
            if (tank == except) {
                continue;
            }
            // A moving tank occupies both cells during movement.
            if (tank.coordinates().equals(coordinates) || tank.destinationCoordinates().equals(coordinates)) {
                return tank;
            }
        }
        return null;
    }

    private Bullet findBulletAt(GridPoint2 coordinates, Bullet except) {
        for (Bullet bullet : bullets) {
            if (bullet == except) {
                continue;
            }
            if (bullet.coordinates().equals(coordinates)) {
                return bullet;
            }
        }
        return null;
    }

    private void damageTank(Tank tank, int damage) {
        tank.applyDamage(damage);
        if (tank.health() <= 0) {
            removeTank(tank);
        }
    }

    private void addBullet(Bullet bullet) {
        bullets.add(bullet);
        notifyAdded(bullet);
    }

    private void removeBullet(Bullet bullet) {
        if (bullets.remove(bullet)) {
            notifyRemoved(bullet);
        }
    }

    private void removeTank(Tank tank) {
        boolean removed = false;
        if (tank != playerTank) {
            removed = enemyTanks.remove(tank);
        }
        removed = allTanks.remove(tank) || removed;
        if (removed) {
            notifyRemoved(tank);
        }
    }

    private void notifyAdded(Object object) {
        for (GameWorldObserver observer : observers) {
            observer.onObjectAdded(object);
        }
    }

    private void notifyRemoved(Object object) {
        for (GameWorldObserver observer : observers) {
            observer.onObjectRemoved(object);
        }
    }
}
