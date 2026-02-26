package ru.mipt.bit.platformer.level;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.model.TreeObstacle;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TextLevelLayoutParser {
    public LevelLayout parse(String text) {
        List<String> rows = normalize(text);
        int height = rows.size();
        int width = rows.get(0).length();

        List<TreeObstacle> trees = new ArrayList<>();
        GridPoint2 playerStart = null;

        for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
            String row = rows.get(rowIndex);
            if (row.length() != width) {
                throw new IllegalArgumentException("All level rows must have the same length");
            }
            for (int x = 0; x < row.length(); x++) {
                char symbol = row.charAt(x);
                int y = height - 1 - rowIndex;
                GridPoint2 coordinates = new GridPoint2(x, y);
                if (symbol == 'T') {
                    trees.add(new TreeObstacle(coordinates));
                } else if (symbol == 'X') {
                    if (playerStart != null) {
                        throw new IllegalArgumentException("Level must contain only one player start (X)");
                    }
                    playerStart = coordinates;
                } else if (symbol != '_') {
                    throw new IllegalArgumentException("Unsupported symbol in level file: " + symbol);
                }
            }
        }

        if (playerStart == null) {
            throw new IllegalArgumentException("Level must contain player start (X)");
        }

        return new LevelLayout(width, height, playerStart, trees);
    }

    private List<String> normalize(String text) {
        List<String> rows = text.replace("\r", "").lines()
                .filter(line -> !line.isBlank())
                .collect(Collectors.toList());
        if (rows.isEmpty()) {
            throw new IllegalArgumentException("Level text is empty");
        }
        return rows;
    }
}
