package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TankHealthTest {
    @Test
    public void defaultsHealthToHundred() {
        Tank tank = new Tank(new GridPoint2(1, 1));

        assertEquals(100, tank.health());
        assertEquals(100, tank.maxHealth());
    }

    @Test
    public void supportsCustomInitialHealth() {
        Tank tank = new Tank(new GridPoint2(1, 1), 87);

        assertEquals(87, tank.health());
        assertEquals(87, tank.maxHealth());
    }
}
