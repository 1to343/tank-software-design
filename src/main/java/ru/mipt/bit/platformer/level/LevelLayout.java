package ru.mipt.bit.platformer.level;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.model.TreeObstacle;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class LevelLayout {
    private final int width;
    private final int height;
    private final GridPoint2 playerStartCoordinates;
    private final List<TreeObstacle> treeObstacles;

    public LevelLayout(int width, int height, GridPoint2 playerStartCoordinates, Collection<TreeObstacle> treeObstacles) {
        this.width = width;
        this.height = height;
        this.playerStartCoordinates = new GridPoint2(playerStartCoordinates);
        this.treeObstacles = Collections.unmodifiableList(new ArrayList<>(treeObstacles));
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public GridPoint2 playerStartCoordinates() {
        return new GridPoint2(playerStartCoordinates);
    }

    public List<TreeObstacle> treeObstacles() {
        return treeObstacles;
    }
}
