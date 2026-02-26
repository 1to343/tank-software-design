package ru.mipt.bit.platformer.level;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TextLevelLayoutParserTest {
    @Test
    public void parsesTreesAndPlayerStartFromText() {
        String text =
                "T__\n" +
                "_X_\n" +
                "__T\n";

        LevelLayout layout = new TextLevelLayoutParser().parse(text);

        assertEquals(3, layout.width());
        assertEquals(3, layout.height());
        assertEquals(new GridPoint2(1, 1), layout.playerStartCoordinates());
        assertEquals(2, layout.treeObstacles().size());
        assertTrue(layout.treeObstacles().stream().anyMatch(tree -> tree.coordinates().equals(new GridPoint2(0, 2))));
        assertTrue(layout.treeObstacles().stream().anyMatch(tree -> tree.coordinates().equals(new GridPoint2(2, 0))));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsTextWithoutPlayer() {
        new TextLevelLayoutParser().parse("___\n_T_\n___\n");
    }
}
