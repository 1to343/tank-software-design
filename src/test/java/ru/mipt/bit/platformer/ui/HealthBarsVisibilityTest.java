package ru.mipt.bit.platformer.ui;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class HealthBarsVisibilityTest {
    @Test
    public void togglesVisibility() {
        HealthBarsVisibility visibility = new HealthBarsVisibility();

        assertFalse(visibility.isVisible());
        visibility.toggle();
        assertTrue(visibility.isVisible());
        visibility.toggle();
        assertFalse(visibility.isVisible());
    }
}
