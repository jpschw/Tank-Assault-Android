package com.satecha.tankassault;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapRenderer;
import com.satecha.tankassault.com.satecha.tankassault.enemies.Enemy;
//import com.satecha.tankassault.com.satecha.tankassault.enemies.EnemyTank;
import com.satecha.tankassault.com.satecha.tankassault.ui.DirectionPedals;
import com.satecha.tankassault.com.satecha.tankassault.ui.MainMenu;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;
import com.satecha.tankassault.com.satecha.tankassault.ui.WeaponControls;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class TAGame extends ApplicationAdapter implements InputProcessor
{
    // UI
    private static MainMenu mainMenu;
    public static DirectionPedals directionPedals;
    public static WeaponControls weaponControls;

    // LibGDX stuff
	public static SpriteBatch batch;
    public static OrthographicCamera camera;
    TiledMapRenderer tiledMapRenderer;

    // Entities
    public static Player player;
    public static ConcurrentHashMap<String, Enemy> enemies;
    public static ConcurrentHashMap<String, Projectile> projectiles;
    public static TileMap tilemap;

    // Input
    public static HashMap<Integer, TouchInfo> touches = new HashMap<Integer,TouchInfo>();

    // Timers
    private Timer updateSceneTimer;
    private Timer spawnEnemiesTimer;

    @Override
	public void create()
    {
        // Load assets (graphics, sounds, and particles)
        Assets.load();

        // Create spritebatch
		batch = new SpriteBatch();

        // Open main menu
        mainMenu = new MainMenu(this);
        mainMenu.open();
	}

    /**
     * This method gets called by the main menu
     * when the user presses Start Game
     */
    public void startGame()
    {
        // Setup camera
        float w = Gdx.graphics.getWidth();
        float h = Gdx.graphics.getHeight();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, w, h);
        camera.zoom = 1.2f; // If changing this, you need to set TILE_WIDTH and TILE_HEIGHT to be 128 / camera.zoom
        camera.update();

        // Initialize constants
        setConstants();

        // Setup input
        Gdx.input.setInputProcessor(this);
        for(int i = 0; i < 5; i++)
            touches.put(i, new TouchInfo());

        // Create tilemap
        tilemap = new TileMap();

        // Create player
        player  = new Player();

        // Create enemies map
        enemies = new ConcurrentHashMap<String, Enemy>();

        // Create projectiles map
        projectiles = new ConcurrentHashMap<String, Projectile>();

        // Create direction pedals
        directionPedals = new DirectionPedals();

        // Create weapon controls
        weaponControls = new WeaponControls();

        // Start timer threads
        initTimers();

        for (int i = 0; i < 5; i++) {
            Enemy e = new Enemy(500 + (i*50), 500 + (i*50));
            enemies.put(e.getId(), e);
        }
    }

    /**
     * Initializes members in the Const class
     */
    private void setConstants()
    {
        Const.SCREEN_WIDTH  = Gdx.graphics.getWidth();
        Const.SCREEN_HEIGHT = Gdx.graphics.getHeight();
    }

    /**
     * Initializes and starts all timer threads
     */
    private void initTimers()
    {
        updateSceneTimer = new Timer();
        spawnEnemiesTimer = new Timer();
        updateSceneTimer.scheduleTask(new Task()
        {
            @Override
            public void run() {
                updateScene();
            }
        }, 0, 0.016f);
        spawnEnemiesTimer.scheduleTask(new Task()
        {
            @Override
            public void run()
            {
                spawnEnemies();
            }
        }, 0, 5);
    }

    private void spawnEnemies()
    {
        //spawn enemies here
    }

    @Override
	public void render()
    {
        // Clear scene
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // If the main menu is open draw it
        if (mainMenu != null && mainMenu.isOpen()) {
            mainMenu.draw();
        }
        // Otherwise, draw the game
        else {
            drawScene();
        }
	}

    /**
     * All updates should go here.
     * Like changing a sprite's x position for example.
     */
    public void updateScene()
    {
        camera.update();

        // Update tilemap
        tilemap.update();

        // Update projectiles
        for (Projectile projectile : projectiles.values())
            projectile.update();

        // Update enemies
        for (Enemy enemy : enemies.values())
            enemy.update();

        // Update player
        player.update();

        // Update direction pedals
        directionPedals.update();

        // Update weapon controls
        weaponControls.update();
    }

    /**
     * Only drawing should be done here.
     * All objects should draw themselves via object.draw() methods.
     */
    public void drawScene()
    {
        // Draw tiles
        tilemap.draw();

        batch.begin();

            // Draw player
            player.draw();

            // Draw enemies
            for (Enemy enemy : enemies.values())
                enemy.draw();

            // Draw projectiles
            for (Projectile projectile : projectiles.values())
                projectile.draw();

            // Draw particles
            Particles.draw();

            // Draw pedals
            directionPedals.draw();

            // Draw weapon controls
            weaponControls.draw();

        batch.end();
    }

    /**
     * Clean up
     */
    @Override
    public void dispose()
    {
        if (batch != null)
            batch.dispose();
        if (Assets.manager != null)
            Assets.manager.dispose();
        if (mainMenu != null && mainMenu.isOpen())
            mainMenu.dispose();
    }

    @Override
    public boolean keyUp(int keycode)
    {
        return false;
    }

    @Override
    public boolean keyDown(int keycode)
    {
        if(keycode == Input.Keys.LEFT || keycode == Input.Keys.A)
            TAGame.player.setAngle(TAGame.player.getAngle() + 20);
        if(keycode == Input.Keys.RIGHT || keycode == Input.Keys.D)
            TAGame.player.setAngle(TAGame.player.getAngle() - 20);
        if(keycode == Input.Keys.UP || keycode == Input.Keys.W) {
            byte direction = 1;
            TAGame.player.movePlayer(direction);
        }
        if(keycode == Input.Keys.DOWN || keycode == Input.Keys.S) {
            byte direction = -1;
            TAGame.player.movePlayer(direction);
        }
        if(keycode == Input.Keys.SPACE) {
            Projectile p = new Projectile();
            p.fire();
        }
        return false;
    }

    @Override
    public boolean keyTyped(char character)
    {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button)
    {
        if (pointer < 5){
            touches.get(pointer).touchX = screenX;
            touches.get(pointer).touchY = screenY;
            touches.get(pointer).touched = true;
        }
        return true;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button)
    {
        if (pointer < 5){
            touches.get(pointer).touchX = 0;
            touches.get(pointer).touchY = 0;
            touches.get(pointer).touched = false;
        }
        return true;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        if (pointer < 5) {
            touches.get(pointer).touchX = screenX;
            touches.get(pointer).touchY = screenY;
        }
        return true;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY)
    {
        return false;
    }

    @Override
    public boolean scrolled(int amount)
    {
        return false;
    }

}
