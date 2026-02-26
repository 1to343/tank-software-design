package ru.mipt.bit.platformer.ai;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.Tank;
import ru.mipt.bit.platformer.model.TreeObstacle;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class RandomTankSpawnerTest {
    @Test
    public void spawnsEnemiesOnFreeCells() {
        GameField field = new GameField(10, 8, List.of(new TreeObstacle(new GridPoint2(1, 1))));
        GridPoint2 player = new GridPoint2(2, 2);

        List<Tank> enemies = new RandomTankSpawner(new Random(42)).spawnEnemies(field, player, 4);

        assertEquals(4, enemies.size());
        Set<String> unique = new HashSet<>();
        for (Tank enemy : enemies) {
            GridPoint2 c = enemy.coordinates();
            assertTrue(field.isInside(c));
            assertFalse(field.isBlocked(c));
            assertFalse(c.equals(player));
            unique.add(c.x + ":" + c.y);
        }
        assertEquals(enemies.size(), unique.size());
    }
}
