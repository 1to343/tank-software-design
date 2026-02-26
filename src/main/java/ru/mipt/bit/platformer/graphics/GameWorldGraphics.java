package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.g2d.Batch;
import ru.mipt.bit.platformer.model.Bullet;
import ru.mipt.bit.platformer.model.GameWorld;
import ru.mipt.bit.platformer.model.Tank;
import ru.mipt.bit.platformer.model.TreeObstacle;
import ru.mipt.bit.platformer.observer.GameWorldObserver;
import ru.mipt.bit.platformer.ui.HealthBarsVisibility;
import ru.mipt.bit.platformer.util.TileMovement;

import java.util.LinkedHashMap;
import java.util.Map;

public class GameWorldGraphics implements GameWorldObserver {
    private final GameFieldGraphics gameFieldGraphics;
    private final HealthBarsVisibility healthBarsVisibility;
    private final Map<Object, WorldObjectGraphicsView> objectViews = new LinkedHashMap<>();

    public GameWorldGraphics(GameFieldGraphics gameFieldGraphics, HealthBarsVisibility healthBarsVisibility) {
        this.gameFieldGraphics = gameFieldGraphics;
        this.healthBarsVisibility = healthBarsVisibility;
    }

    public void bind(GameWorld gameWorld) {
        gameWorld.addObserver(this);
    }

    public void renderGround() {
        gameFieldGraphics.render();
    }

    public void renderObjects(Batch batch) {
        TileMovement tileMovement = gameFieldGraphics.tileMovement();
        for (WorldObjectGraphicsView view : objectViews.values()) {
            view.render(batch, tileMovement);
        }
    }

    public void dispose() {
        for (WorldObjectGraphicsView view : objectViews.values()) {
            view.dispose();
        }
        objectViews.clear();
        gameFieldGraphics.dispose();
    }

    @Override
    public void onObjectAdded(Object object) {
        objectViews.put(object, createView(object));
    }

    @Override
    public void onObjectRemoved(Object object) {
        WorldObjectGraphicsView removed = objectViews.remove(object);
        if (removed != null) {
            removed.dispose();
        }
    }

    private WorldObjectGraphicsView createView(Object object) {
        if (object instanceof Tank) {
            Tank tank = (Tank) object;
            TankGraphicsView tankGraphics = new TankGraphics(tank);
            return new HealthBarTankGraphicsDecorator(tankGraphics, tank, healthBarsVisibility);
        }
        if (object instanceof TreeObstacle) {
            return new TreeObstacleGraphics(gameFieldGraphics.groundLayer(), (TreeObstacle) object);
        }
        if (object instanceof Bullet) {
            return new BulletGraphics((Bullet) object);
        }
        throw new IllegalArgumentException("Unsupported object type for graphics: " + object.getClass());
    }
}
