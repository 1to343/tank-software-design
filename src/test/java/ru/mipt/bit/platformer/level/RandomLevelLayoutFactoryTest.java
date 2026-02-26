package ru.mipt.bit.platformer.level;

import org.junit.Test;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RandomLevelLayoutFactoryTest {
    @Test
    public void generatesPlayerAndTreesInsideBoundsWithoutOverlap() {
        LevelLayout layout = new RandomLevelLayoutFactory(10, 8, 10, new Random(123)).createLevelLayout();

        assertTrue(layout.playerStartCoordinates().x >= 0 && layout.playerStartCoordinates().x < layout.width());
        assertTrue(layout.playerStartCoordinates().y >= 0 && layout.playerStartCoordinates().y < layout.height());

        Set<String> occupied = new HashSet<>();
        occupied.add(layout.playerStartCoordinates().x + ":" + layout.playerStartCoordinates().y);
        layout.treeObstacles().forEach(tree -> {
            assertTrue(tree.coordinates().x >= 0 && tree.coordinates().x < layout.width());
            assertTrue(tree.coordinates().y >= 0 && tree.coordinates().y < layout.height());
            occupied.add(tree.coordinates().x + ":" + tree.coordinates().y);
        });

        assertEquals(layout.treeObstacles().size() + 1, occupied.size());
    }
}
