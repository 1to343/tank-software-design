package ru.mipt.bit.platformer.level;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.model.TreeObstacle;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class RandomLevelLayoutFactory implements LevelLayoutFactory {
    private final int width;
    private final int height;
    private final int treeCount;
    private final Random random;

    public RandomLevelLayoutFactory(int width, int height, int treeCount, Random random) {
        this.width = width;
        this.height = height;
        this.treeCount = treeCount;
        this.random = random;
    }

    @Override
    public LevelLayout createLevelLayout() {
        GridPoint2 playerStart = randomPoint();
        Set<GridPoint2> used = new HashSet<>();
        used.add(new GridPoint2(playerStart));

        List<TreeObstacle> trees = new ArrayList<>();
        while (trees.size() < treeCount && used.size() < width * height) {
            GridPoint2 point = randomPoint();
            if (used.add(new GridPoint2(point))) {
                trees.add(new TreeObstacle(point));
            }
        }
        return new LevelLayout(width, height, playerStart, trees);
    }

    private GridPoint2 randomPoint() {
        return new GridPoint2(random.nextInt(width), random.nextInt(height));
    }
}
