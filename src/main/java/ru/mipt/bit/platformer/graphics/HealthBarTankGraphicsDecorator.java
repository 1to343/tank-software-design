package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import ru.mipt.bit.platformer.model.Tank;
import ru.mipt.bit.platformer.ui.HealthBarsVisibility;
import ru.mipt.bit.platformer.util.TileMovement;

public class HealthBarTankGraphicsDecorator implements TankGraphicsView {
    private static final float BAR_HEIGHT_PX = 6f;
    private static final float BAR_MARGIN_PX = 2f;

    private final TankGraphicsView delegate;
    private final Tank tank;
    private final HealthBarsVisibility healthBarsVisibility;
    private final Texture pixelTexture;

    public HealthBarTankGraphicsDecorator(TankGraphicsView delegate, Tank tank, HealthBarsVisibility healthBarsVisibility) {
        this.delegate = delegate;
        this.tank = tank;
        this.healthBarsVisibility = healthBarsVisibility;

        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.WHITE);
        pixmap.fill();
        pixelTexture = new Texture(pixmap);
        pixmap.dispose();
    }

    @Override
    public void render(Batch batch, TileMovement tileMovement) {
        delegate.render(batch, tileMovement);
        if (!healthBarsVisibility.isVisible()) {
            return;
        }

        float tileWidth = tileMovement.getTileLayer().getTileWidth();
        float tileHeight = tileMovement.getTileLayer().getTileHeight();
        float x = tank.coordinates().x * tileWidth;
        float y = tank.coordinates().y * tileHeight + tileHeight - BAR_HEIGHT_PX - BAR_MARGIN_PX;
        float width = tileWidth;

        Color previousColor = batch.getColor();
        batch.setColor(Color.DARK_GRAY);
        batch.draw(pixelTexture, x, y, width, BAR_HEIGHT_PX);

        float ratio = tank.maxHealth() == 0 ? 0f : (float) tank.health() / (float) tank.maxHealth();
        ratio = Math.max(0f, Math.min(1f, ratio));
        batch.setColor(ratio > 0.4f ? Color.LIME : Color.RED);
        batch.draw(pixelTexture, x, y, width * ratio, BAR_HEIGHT_PX);
        batch.setColor(previousColor);
    }

    @Override
    public void dispose() {
        delegate.dispose();
        pixelTexture.dispose();
    }
}
