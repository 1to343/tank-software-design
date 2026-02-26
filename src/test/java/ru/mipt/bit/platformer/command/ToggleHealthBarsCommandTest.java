package ru.mipt.bit.platformer.command;

import org.junit.Test;
import ru.mipt.bit.platformer.ui.HealthBarsVisibility;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ToggleHealthBarsCommandTest {
    @Test
    public void togglesHealthBarsVisibility() {
        HealthBarsVisibility visibility = new HealthBarsVisibility();
        ToggleHealthBarsCommand command = new ToggleHealthBarsCommand(visibility);

        assertFalse(visibility.isVisible());
        command.execute();
        assertTrue(visibility.isVisible());
        command.execute();
        assertFalse(visibility.isVisible());
    }
}
