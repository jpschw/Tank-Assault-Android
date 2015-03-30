package com.satecha.tankassault.com.satecha.tankassault.ui;

import com.satecha.tankassault.Assets;
import com.satecha.tankassault.Const;
import com.satecha.tankassault.Projectile;
import com.satecha.tankassault.TAGame;

public class WeaponControls
{
    /**
     * Check if user is pressing the FIRE button
     */
    public void update()
    {
        if (TAGame.touches.get(0).touched) {
            if (TAGame.touches.get(0).touchX > Const.SCREEN_WIDTH - (Const.TILE_WIDTH * 2)
                    && TAGame.touches.get(0).touchY > Const.SCREEN_HEIGHT - (Const.TILE_HEIGHT * 2)) {
                Projectile p = new Projectile();
                p.fire();
            }
        }
        if (TAGame.touches.get(1).touched) {
            if (TAGame.touches.get(1).touchX > Const.SCREEN_WIDTH - (Const.TILE_WIDTH * 2)
                    && TAGame.touches.get(1).touchY > Const.SCREEN_HEIGHT - (Const.TILE_HEIGHT * 2)) {
                Projectile p = new Projectile();
                p.fire();
            }
        }
    }

    public void draw()
    {
        TAGame.batch.draw(
            Assets.textureRegions[3][2],
            Const.SCREEN_WIDTH - (Const.TILE_WIDTH * 2), // x
            0, // y
            0, // origin x
            0, // origin y
            Const.TILE_WIDTH  * 2,  // width
            Const.TILE_HEIGHT * 2,  // height
            1,  // scale x
            1,  // scale y
            0   // angle
        );
    }
}
