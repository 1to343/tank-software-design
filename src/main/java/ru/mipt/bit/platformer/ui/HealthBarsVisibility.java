package ru.mipt.bit.platformer.ui;

public class HealthBarsVisibility {
    private boolean visible;

    public boolean isVisible() {
        return visible;
    }

    public void toggle() {
        visible = !visible;
    }
}
