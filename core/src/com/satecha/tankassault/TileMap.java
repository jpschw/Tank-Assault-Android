package com.satecha.tankassault;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;

import java.util.Iterator;

public class TileMap
{
    private static ShapeRenderer sr;

    public  static TiledMap tiledMap;
    public  static TiledMapRenderer renderer;

    private static MapLayer   collisionObjectLayer;
    public  static MapObjects collisionObjects;

    /**
     * Initializes the renderer and loads the tile map
     */
    public TileMap ()
    {
        // Add shape renderer
        sr = new ShapeRenderer();

        // Load map data
        tiledMap = new TmxMapLoader().load("map.tmx");
        renderer = new OrthogonalTiledMapRenderer(tiledMap);

        // Load collision map data
        collisionObjectLayer = tiledMap.getLayers().get("collision");
        collisionObjects = collisionObjectLayer.getObjects();
    }

    /**
     * Updates the camera position over the map.
     * Basically moves it based on the player's coordinates
     */
    public void update()
    {

    }

    /**
     * Draws all the tiles
     */
    public void draw()
    {
        renderer.setView(TAGame.camera);
        renderer.render();

        // Uncomment the line below to draw shapes indicating
        // areas that check for collision
        //drawCollisionAreas();
    }

    /**
     * Renders shapes over the collision areas just for debugging purposes
     */
    public void drawCollisionAreas()
    {
        sr.setProjectionMatrix(TAGame.camera.combined);
        for (MapObject object : tiledMap.getLayers().get("collision").getObjects()) {
            if (object instanceof RectangleMapObject) {
                Rectangle rect = ((RectangleMapObject)object).getRectangle();
                sr.begin(ShapeRenderer.ShapeType.Filled);
                sr.rect(rect.x, rect.y, rect.width, rect.height);
                sr.end();
            }
        }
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
