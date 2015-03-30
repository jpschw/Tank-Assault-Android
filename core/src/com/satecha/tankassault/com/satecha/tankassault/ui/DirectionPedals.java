package com.satecha.tankassault.com.satecha.tankassault.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.satecha.tankassault.Assets;
import com.satecha.tankassault.Const;
import com.satecha.tankassault.TAGame;
import com.satecha.tankassault.Utilities;

public class DirectionPedals
{
    public void draw()
    {
        TAGame.batch.draw(
                Assets.textureRegions[3][0],
                0,
                Const.TILE_HEIGHT + 10,
                0, 0,
                Const.TILE_WIDTH, Const.TILE_HEIGHT,
                1, 1,
                0
        );
        TAGame.batch.draw(
            Assets.textureRegions[3][1],
            0,
            5,
            0, 0,
            Const.TILE_WIDTH, Const.TILE_HEIGHT,
            1, 1,
            0
        );
    }

    /**
     * Moves player if user is touching
     */
    public void update()
    {
        // Forward
        if (TAGame.touches.get(0).touched) {
            if (TAGame.touches.get(0).touchX < Const.TILE_WIDTH
                    && -(TAGame.touches.get(0).touchY - Const.SCREEN_HEIGHT) > Const.TILE_HEIGHT
                    && -(TAGame.touches.get(0).touchY - Const.SCREEN_HEIGHT) < Const.TILE_HEIGHT * 2) {
                byte direction = 1;
                TAGame.player.movePlayer(direction);
            }
        }
        if (TAGame.touches.get(1).touched) {
            if (TAGame.touches.get(1).touchX < Const.TILE_WIDTH
                    && -(TAGame.touches.get(0).touchY - Const.SCREEN_HEIGHT) > Const.TILE_HEIGHT
                    && -(TAGame.touches.get(0).touchY - Const.SCREEN_HEIGHT) < Const.TILE_HEIGHT * 2) {
                byte direction = 1;
                TAGame.player.movePlayer(direction);
            }
        }

        // Backward
        if (TAGame.touches.get(0).touched) {
            if (TAGame.touches.get(0).touchX < Const.TILE_WIDTH
                    && -(TAGame.touches.get(0).touchY - Const.SCREEN_HEIGHT) < Const.TILE_HEIGHT) {
                byte direction = -1;
                TAGame.player.movePlayer(direction);
            }
        }
        if (TAGame.touches.get(1).touched) {
            if (TAGame.touches.get(1).touchX < Const.TILE_WIDTH
                    && -(TAGame.touches.get(1).touchY - Const.TILE_HEIGHT * 2) < Const.TILE_WIDTH) {
                byte direction = -1;
                TAGame.player.movePlayer(direction);
            }
        }
    }

}
