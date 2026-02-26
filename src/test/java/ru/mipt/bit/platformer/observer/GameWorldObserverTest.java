package ru.mipt.bit.platformer.observer;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.GameWorld;
import ru.mipt.bit.platformer.model.Tank;
import ru.mipt.bit.platformer.model.TreeObstacle;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class GameWorldObserverTest {
    @Test
    public void observerReceivesInitialObjectsAndBulletAddRemoveEvents() {
        GameField field = new GameField(10, 8, List.of(new TreeObstacle(new GridPoint2(5, 5))));
        Tank player = new Tank(new GridPoint2(1, 1));
        Tank enemy = new Tank(new GridPoint2(4, 1));
        GameWorld world = new GameWorld(field, player, List.of(enemy));

        RecordingObserver observer = new RecordingObserver();
        world.addObserver(observer);

        assertEquals(3, observer.added.size()); // tree + player + enemy

        world.shoot(player);
        assertEquals(4, observer.added.size());
        world.tick(0f, 1f);
        world.tick(0f, 1f);

        assertTrue(observer.removed.size() >= 1);
    }

    private static class RecordingObserver implements GameWorldObserver {
        private final List<Object> added = new ArrayList<>();
        private final List<Object> removed = new ArrayList<>();

        @Override
        public void onObjectAdded(Object object) {
            added.add(object);
        }

        @Override
        public void onObjectRemoved(Object object) {
            removed.add(object);
        }
    }
}
