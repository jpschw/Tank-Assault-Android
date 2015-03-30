package com.satecha.tankassault;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Rectangle;

public class Player extends Drawable
{
    private float velocity = 0;

    public Player()
    {
        setTextureX(5);
        setTextureY(0);
        setX(Const.SCREEN_WIDTH  / 2);
        setY(Const.SCREEN_HEIGHT / 2);
        // Initial alignment of camera with player
        TAGame.camera.position.set(getX(), getY(), 0);
    }

    @Override
    public void update()
    {
        // Update player angle based on accelerometer
        updatePlayerAngle();

        // Update player velocity
        updateVelocity();

        // Update player position
        updatePlayerPosition();
    }

    /**
     * Updates the player's angle based on the accelerometer
     */
    private void updatePlayerAngle()
    {
        float increment = 0;
        if (Gdx.input.getAccelerometerY() > 0.7 || Gdx.input.getAccelerometerY() < -0.7)
            increment += (Gdx.input.getAccelerometerY() > 0) ? -1 : 1;

        // If the velocity is greater than zero then rotate normally
        if (velocity >= 0) {
            TAGame.player.setAngle(TAGame.player.getAngle() + increment);
        }
        // Velocity is less than zero so reverse the rotation angle because player is backing up
        else {
            TAGame.player.setAngle(TAGame.player.getAngle() - increment);
        }
    }

    /**
     * Increase or decrease velocity towards zero
     */
    private void updateVelocity()
    {
        if (velocity > 0)
            velocity -= 0.05f;
        if (velocity < 0)
            velocity += 0.05f;
    }

    /**
     * Moves the player based on the current velocity
     */
    private void updatePlayerPosition()
    {
        // Get rect of player if he was to move
        Rectangle playerRect = getRect();
        playerRect.setX(getX() + (float)Math.cos(Math.toRadians(getAngle())) * velocity);
        playerRect.setY(getY() + (float) Math.sin(Math.toRadians(getAngle())) * velocity);
        // Check for collision any collisions
        if (!TAGame.tilemap.collisionCheck(playerRect)) {
            // There is no collision, move player
            setX(getX() + (float) Math.cos(Math.toRadians(getAngle())) * velocity);
            setY(getY() + (float) Math.sin(Math.toRadians(getAngle())) * velocity);
            // Keep camera positioned over player
            TAGame.camera.position.set(getX(), getY(), 0);
        } else {
            velocity = 0;
        }
    }

    /**
     * Move player by increasing his velocity in a specified direction
     * 1 = forward
     */
    public void movePlayer(byte direction)
    {
        if (direction == 1) {
            if (velocity < Const.PLAYER_MAX_VELOCITY)
                velocity += 0.5f;
        } else {
            if (velocity > -Const.PLAYER_MAX_VELOCITY)
                velocity -= 0.5f;
        }
    }

    /**
     * This draws the player in the center of the screen
     */
    @Override
    public void draw()
    {
        TAGame.batch.draw(
            Assets.textureRegions[getTextureX()][getTextureY()],
            Const.SCREEN_WIDTH  / 2, // x
            Const.SCREEN_HEIGHT / 2, // y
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
        // TODO - open main menu and say game over
    }

}
