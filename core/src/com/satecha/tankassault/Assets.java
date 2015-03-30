package com.satecha.tankassault;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.TextureLoader;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Assets
{
    public static AssetManager manager;
    public static TextureRegion[][] textureRegions;

    private Assets() {}

    /**
     * Loads all the assets
     * Graphics, sounds, and particles
     */
    public static void load()
    {
        manager = new AssetManager();
        loadGraphics();
        loadSounds();
        loadParticles();
    }

    /**
     * Loads graphics
     */
    private static void loadGraphics()
    {
        TextureLoader.TextureParameter param = new TextureLoader.TextureParameter();
        param.minFilter = Texture.TextureFilter.Linear;
        param.genMipMaps = true;
        manager.load("spritesheet.png", Texture.class, param);
        // Block thread until everything is loaded
        manager.finishLoading();
        // Get graphics
        Texture spritesheet = manager.get("spritesheet.png", Texture.class);
        textureRegions = TextureRegion.split(spritesheet, Const.SPRITE_REGION_WIDTH, Const.SPRITE_REGION_HEIGHT);
    }

    /**
     * Loads sounds
     */
    private static void loadSounds()
    {
        // TODO
    }

    /**
     * Loads particles
     */
    private static void loadParticles()
    {
        // TODO
    }

}
