package com.satecha.tankassault.com.satecha.tankassault.enemies;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.satecha.tankassault.Assets;
import com.satecha.tankassault.Const;
import com.satecha.tankassault.Drawable;
import com.satecha.tankassault.TAGame;

public class Enemy extends Drawable
{
    public Enemy(float x, float y)
    {
        setTextureX(6);
        setTextureY(0);
        setX(x);
        setY(y);
    }

    @Override
    public void update()
    {
       byte direction = 1;
       moveEnemy(direction);
       setAngle(getAngle() + 0.8f);
    }

    /**
     * Move enemy if he isn't colliding with any objects
     */
    public void moveEnemy(byte direction)
    {
        // Get rect of enemy if he was to move
        Rectangle enemyRect = getRect();
        enemyRect.setX(getX() + (direction * (float) Math.cos(Math.toRadians(getAngle())) * 2));
        enemyRect.setY(getY() + (direction * (float) Math.sin(Math.toRadians(getAngle())) * 2));
        // Check for collision with this rect
        if (!TAGame.tilemap.collisionCheck(enemyRect)) {
            // There is no collision, move enemy
            setX(getX() + (direction * (float)Math.cos(Math.toRadians(getAngle())) * 2));
            setY(getY() + (direction * (float)Math.sin(Math.toRadians(getAngle())) * 2));
        }
    }

    @Override
    public void draw()
    {
        TAGame.batch.draw(
            Assets.textureRegions[getTextureX()][getTextureY()],
            ((getX() - TAGame.camera.position.x) / 1.2f) + Const.SCREEN_WIDTH / 2, // x
            ((getY() - TAGame.camera.position.y) / 1.2f) + Const.SCREEN_HEIGHT / 2, // y
            getOriginX(), // origin x
            getOriginY(), // origin y
            getWidth(),   // width
            getHeight(),  // height
            getScaleX(),  // scale x
            getScaleY(),  // scale y
            getAngle()    // angle
        );
    }

    @Override
    public void destroy()
    {

    }
}
