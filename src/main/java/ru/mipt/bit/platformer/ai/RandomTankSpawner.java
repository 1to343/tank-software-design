package ru.mipt.bit.platformer.ai;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.Tank;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class RandomTankSpawner {
    private final Random random;

    public RandomTankSpawner(Random random) {
        this.random = random;
    }

    public List<Tank> spawnEnemies(GameField gameField, GridPoint2 playerCoordinates, int enemyCount) {
        Set<String> occupied = new HashSet<>();
        occupied.add(key(playerCoordinates));
        gameField.obstacles().forEach(obstacle -> occupied.add(key(obstacle.coordinates())));

        List<Tank> enemies = new ArrayList<>();
        int maxCells = gameField.width() * gameField.height();
        int attemptsLeft = maxCells * 10;
        while (enemies.size() < enemyCount && attemptsLeft-- > 0) {
            GridPoint2 point = new GridPoint2(random.nextInt(gameField.width()), random.nextInt(gameField.height()));
            String key = key(point);
            if (occupied.contains(key)) {
                continue;
            }
            occupied.add(key);
            enemies.add(new Tank(point));
        }
        return enemies;
    }

    private String key(GridPoint2 point) {
        return point.x + ":" + point.y;
    }
}
