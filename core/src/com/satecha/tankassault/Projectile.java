package com.satecha.tankassault;

import com.badlogic.gdx.graphics.g2d.ParticleEffectPool.PooledEffect;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;

public class Projectile extends Drawable
{
    public Projectile()
    {
        setTextureX(4);
        setTextureY(4);
        setWidth(Const.TILE_WIDTH / 8);
        setHeight(Const.TILE_HEIGHT / 8);
        setOriginX(getWidth() / 2);
        setOriginY(getHeight() / 2);
    }

    @Override
    public void update()
    {
        // Get rect of projectile if it was to move
        Rectangle projRect = getRect();
        projRect.setX(projRect.getX() + (float)Math.cos(Math.toRadians(getAngle())) * 4);
        projRect.setY(projRect.getY() + (float) Math.sin(Math.toRadians(getAngle())) * 4);
        // Check for collision with this rect
        if (!collisionCheck(projRect)) {
            // There is no collision, move player
            setX(getX() + (float)Math.cos(Math.toRadians(getAngle())) * 4);
            setY(getY() + (float)Math.sin(Math.toRadians(getAngle())) * 4);
        }
        // Collision, remove projectile
        else {
            TAGame.projectiles.remove(getId());
        }
    }

    public void fire()
    {
        // Get location of the player's cannon
        setAngle(TAGame.player.getAngle());
        float x = (Const.SCREEN_WIDTH  / 2) + TAGame.player.getOriginX() + ((float)Math.cos(Math.toRadians(getAngle())) * TAGame.player.getOriginX());
        float y = (Const.SCREEN_HEIGHT / 2) + TAGame.player.getOriginY() + ((float)Math.sin(Math.toRadians(getAngle())) * TAGame.player.getOriginY());

        // Set projectile position
        setX(x - getOriginX());
        setY(y - getOriginY());

        // Add projectile
        TAGame.projectiles.put(getId(), this);

        // Add small explosion effect to tank cannon
        PooledEffect effect = Particles.explosionEffectPool.obtain();
        effect.setPosition(x,y);
        Particles.particles.add(effect);
    }

    @Override
    public void destroy()
    {

    }

    /**
     * Checks for collisions based on the 'collision' layer
     * in the tile map
     */
    public boolean collisionCheck(Rectangle rect)
    {
        for (RectangleMapObject rectangleObject : TileMap.collisionObjects.getByType(RectangleMapObject.class)) {
            if (Intersector.overlaps(rectangleObject.getRectangle(), rect))
                return true;
        }
        return false;
    }
}
