package com.satecha.tankassault;

import com.badlogic.gdx.Gdx;

public class Utilities
{
    public static float getAngleOfLineBetweenTwoPoints(float x1, float y1, float x2, float y2)
    {
        return (float)Math.toDegrees(Math.atan2(y1 - y2, x1 - x2));
    }

    public static float getDistanceOfLineBetweenTwoPoints(float x1, float y1, float x2, float y2)
    {
        return (float)Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
    }

    public static CharSequence getFPS()
    {
        Integer fps = Gdx.graphics.getFramesPerSecond();
        return "FPS: " + fps.toString();
    }

}