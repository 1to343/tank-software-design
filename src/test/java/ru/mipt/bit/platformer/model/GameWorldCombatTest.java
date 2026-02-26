package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class GameWorldCombatTest {
    @Test
    public void shootingCreatesBulletAndBulletDamagesTankOnTick() {
        GameField field = new GameField(10, 8, List.of());
        Tank player = new Tank(new GridPoint2(1, 1));
        Tank enemy = new Tank(new GridPoint2(3, 1));
        GameWorld world = new GameWorld(field, player, List.of(enemy));
        world.shoot(player);

        assertEquals(1, world.bullets().size());
        world.tick(0f, 1f);
        assertEquals(0, world.bullets().size());
        assertEquals(66, enemy.health());
    }

    @Test
    public void adjacentShotDamagesImmediatelyWithoutBullet() {
        GameField field = new GameField(10, 8, List.of());
        Tank player = new Tank(new GridPoint2(1, 1));
        Tank enemy = new Tank(new GridPoint2(2, 1));
        GameWorld world = new GameWorld(field, player, List.of(enemy));

        world.shoot(player);

        assertEquals(0, world.bullets().size());
        assertEquals(66, enemy.health());
    }

    @Test
    public void deadTankRemovedFromEnemyList() {
        GameField field = new GameField(10, 8, List.of());
        Tank player = new Tank(new GridPoint2(1, 1));
        Tank enemy = new Tank(new GridPoint2(2, 1), 30);
        GameWorld world = new GameWorld(field, player, List.of(enemy));

        world.shoot(player);

        assertEquals(0, world.enemyTanks().size());
        assertEquals(1, world.allTanks().size());
    }

    @Test
    public void shootingHasCooldown() {
        GameField field = new GameField(10, 8, List.of());
        Tank player = new Tank(new GridPoint2(1, 1));
        GameWorld world = new GameWorld(field, player, List.of());

        world.shoot(player);
        world.shoot(player);

        assertEquals(1, world.bullets().size());

        world.tick(0.4f, 1f);
        world.shoot(player);

        assertEquals(2, world.bullets().size());
    }
}
