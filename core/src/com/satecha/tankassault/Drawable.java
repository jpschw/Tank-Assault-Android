package com.satecha.tankassault;

import com.badlogic.gdx.math.Rectangle;
import com.satecha.tankassault.Assets;
import com.satecha.tankassault.TAGame;

import java.util.UUID;

public abstract class Drawable
{
    private String id;

    private int textureX;
    private int textureY;

    private final Object positionLock = new Object();
    private float x;
    private float y;

    private float width;
    private float height;

    private final Object angleLock = new Object();
    private float angle;

    private float originX;
    private float originY;
    private float scaleX;
    private float scaleY;

    /**
     * Constructor simply generates a unique id for this entity
     * so we can use it for easy and instant identification in hashmaps
     */
    public Drawable()
    {
        UUID uniqueId = UUID.randomUUID();
        id = uniqueId.toString();

        setX(0);
        setY(0);
        setWidth(Const.TILE_WIDTH);
        setHeight(Const.TILE_HEIGHT);
        setAngle(0);
        setOriginX(getWidth() / 2);
        setOriginY(getHeight() / 2);
        setScaleX(1);
        setScaleY(1);
    }

    /**
     * All updates to this entity should be done here.
     * Such as collision checks.
     */
    public abstract void update();

    /**
     * Suicide this entity (remove itself from collection)
     */
    public abstract void destroy();

    /**
     * Draws this entity. The statement that invokes this method
     * must be wrapped in batch.begin() and batch.end().
     */
    public void draw()
    {
        TAGame.batch.draw(
            Assets.textureRegions[getTextureX()][getTextureY()],
            getX(), // x
            getY(), // y
            getOriginX(), // origin x
            getOriginY(), // origin y
            getWidth(),   // width
            getHeight(),  // height
            getScaleX(),  // scale x
            getScaleY(),  // scale y
            getAngle()    // angle
        );
    }

    public String getId()
    {
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public int getTextureX()
    {
        return textureX;
    }

    public void setTextureX(int textureX)
    {
        this.textureX = textureX;
    }

    public int getTextureY()
    {
        return textureY;
    }

    public void setTextureY(int textureY)
    {
        this.textureY = textureY;
    }

    public float getX()
    {
        synchronized (positionLock) {
            return x;
        }
    }

    public void setX(float x)
    {
        synchronized (positionLock) {
            this.x = x;
        }
    }

    public float getY()
    {
        synchronized (positionLock) {
            return y;
        }
    }

    public void setY(float y)
    {
        synchronized (positionLock) {
            this.y = y;
        }
    }

    public float getWidth()
    {
        return width;
    }

    public void setWidth(float width)
    {
        this.width = width;
    }

    public float getHeight()
    {
        return height;
    }

    public void setHeight(float height)
    {
        this.height = height;
    }

    public float getAngle()
    {
        synchronized (angleLock) {
            return angle;
        }
    }

    public void setAngle(float angle)
    {
        synchronized (angleLock) {
            this.angle = angle;
        }
    }

    public float getOriginX()
    {
        return originX;
    }

    public void setOriginX(float originX)
    {
        this.originX = originX;
    }

    public float getOriginY()
    {
        return originY;
    }

    public void setOriginY(float originY)
    {
        this.originY = originY;
    }

    public float getScaleX()
    {
        return scaleX;
    }

    public void setScaleX(float scaleX)
    {
        this.scaleX = scaleX;
    }

    public float getScaleY()
    {
        return scaleY;
    }

    public void setScaleY(float scaleY) {
        this.scaleY = scaleY;
    }

    public Rectangle getRect()
    {
        return new Rectangle(getX(), getY(), getWidth(), getHeight());
    }
}
