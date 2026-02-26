package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import ru.mipt.bit.platformer.model.Bullet;
import ru.mipt.bit.platformer.util.TileMovement;

public class BulletGraphics implements WorldObjectGraphicsView {
    private final Bullet bullet;
    private final Texture pixelTexture;

    public BulletGraphics(Bullet bullet) {
        this.bullet = bullet;
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.WHITE);
        pixmap.fill();
        pixelTexture = new Texture(pixmap);
        pixmap.dispose();
    }

    @Override
    public void render(Batch batch, TileMovement tileMovement) {
        float tileWidth = tileMovement.getTileLayer().getTileWidth();
        float tileHeight = tileMovement.getTileLayer().getTileHeight();
        float size = Math.min(tileWidth, tileHeight) * 0.2f;
        float x = bullet.coordinates().x * tileWidth + (tileWidth - size) / 2f;
        float y = bullet.coordinates().y * tileHeight + (tileHeight - size) / 2f;
        Color previous = batch.getColor();
        batch.setColor(Color.GOLD);
        batch.draw(pixelTexture, x, y, size, size);
        batch.setColor(previous);
    }

    @Override
    public void dispose() {
        pixelTexture.dispose();
    }
}
