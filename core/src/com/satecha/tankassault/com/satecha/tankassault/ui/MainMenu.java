package com.satecha.tankassault.com.satecha.tankassault.ui;

import java.util.HashMap;
import java.util.regex.Pattern;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button.ButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton.ImageButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.utils.Timer.Task;
import com.satecha.tankassault.Const;
import com.satecha.tankassault.HTTPMethods;
import com.satecha.tankassault.TAGame;

public class MainMenu
{
    private TAGame game;
    private Stage menuStage;
    private Skin skin;
    private SpriteBatch spriteBatch;

    float backgroundAngle = 0;
    float backgroundDirection = -1f;
    float backgroundOpacity = 1f;

    private Stage leaderboardStage;
    private boolean leaderboardOpen = false;

    public MainMenu(TAGame game)
    {
        this.game = game;
        leaderboardStage = new Stage();

        spriteBatch = new SpriteBatch();
        menuStage   = new Stage();

        skin = new Skin(Gdx.files.internal("uiskin/uiskin.json"));
        skin.add("default", new BitmapFont());

        Gdx.input.setInputProcessor(menuStage);
    }

    public void draw()
    {
        if (leaderboardOpen) {
            // Draw everything else
            leaderboardStage.act(Math.min(Gdx.graphics.getDeltaTime(), 1 / 30f));
            leaderboardStage.draw();
        } else {
            // Draw everything else
            menuStage.act(Math.min(Gdx.graphics.getDeltaTime(), 1 / 30f));
            menuStage.draw();
        }
    }

    public void open()
    {
        // Create table
        Table table = new Table();
        table.setFillParent(true);
        menuStage.addActor(table);

        // Create logo
        Texture logoTexture = new Texture(Gdx.files.internal("logo.png"));
        TextureRegion logoRegion = new TextureRegion(logoTexture);
        Image m = new Image(logoRegion);
        table.add(m);
        table.row();

        // Create start game button
        Texture buttonTexture = new Texture(Gdx.files.internal("startgame.png"));
        TextureRegion buttonRegion = new TextureRegion(buttonTexture);
        ImageButtonStyle buttonStyle = new ImageButtonStyle(skin.get(ButtonStyle.class));
        buttonStyle.imageUp = new TextureRegionDrawable(buttonRegion);
        ImageButton startgamebutton = new ImageButton(buttonStyle);
        table.add(startgamebutton).padBottom(20f);
        table.row();
        ImageButton helpbutton = new ImageButton(buttonStyle);
        table.add(helpbutton).padBottom(18f);
        table.row();

        // Create leaderboard button
        buttonTexture = new Texture(Gdx.files.internal("leaderboard.png"));
        buttonRegion = new TextureRegion(buttonTexture);
        buttonStyle = new ImageButtonStyle(skin.get(ButtonStyle.class));
        buttonStyle.imageUp = new TextureRegionDrawable(buttonRegion);
        ImageButton highscoresbutton = new ImageButton(buttonStyle);
        table.add(highscoresbutton);
        // Add listener to startgame button
        startgamebutton.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {

                Timer.schedule(new Task() {
                    @Override
                    public void run() {

                        if (menuStage != null) {
                            menuStage.getViewport().setWorldHeight(menuStage.getViewport().getWorldHeight() + 1);

                            backgroundOpacity = 1 - (menuStage.getViewport().getWorldHeight() / (Const.SCREEN_HEIGHT * 3));

                            if (backgroundOpacity < 0)
                                backgroundOpacity = 0;

                            if (menuStage.getViewport().getWorldHeight() >= Const.SCREEN_HEIGHT * 3) {
                                // Start game
                                this.cancel();
                                game.startGame();
                                menuStage = null;
                            }
                        }

                    }
                }, 0, 0.001f);
            }
        });

        helpbutton.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {

                // Display instructions
                new Dialog("How to play", skin, "dialog") {
                }.text("\n You have been sent on a mission to exterminate an invading alien species. \n\n Satellites will occasionally drop capsules that contain valuable powerups for you. \n\n Deploy turrets to strengthen your defense effort. \n\n Earth and it's inhabitants need your help! \n\n").button("       CONTINUE       ", true).key(Keys.ENTER, true).show(menuStage);
            }
        });

        // Leaderboard button
        highscoresbutton.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                leaderboardOpen = true;
                menuStage.clear();
                leaderboardStage.clear();
                openLeaderBoard();
                Gdx.input.setInputProcessor(leaderboardStage);
            }
        });
    }

    private void openLeaderBoard()
    {
        // Create table
        Table layoutTable = new Table();
        layoutTable.setFillParent(true);
        leaderboardStage.addActor(layoutTable);

        // Leaderboard image
        Texture leaderboardTexture = new Texture(Gdx.files.internal("leaderboard.png"));
        TextureRegion leaderboardRegion = new TextureRegion(leaderboardTexture);
        Image m = new Image(leaderboardRegion);
        layoutTable.add(m);

        layoutTable.row();

        // Get leaderboard scores
        Table scoresTable = new Table();
        CharSequence s1 = "  ----- Thanks for playing! -----  ";
        Label l1 = new Label(s1, skin);
        scoresTable.add(l1);
        scoresTable.row();
        CharSequence s2 = "  ";
        Label l2 = new Label(s2, skin);
        scoresTable.add(l2);
        scoresTable.row();

        String scoresResult = HTTPMethods.get("getleaderboard.php", null);
        String[] scores = scoresResult.split(Pattern.quote("\\n"));
        for (int i = 0; i < scores.length; i++) {
            String[] scoreStr = scores[i].split("\\|");
            CharSequence s = "#" + (i+1) + " " + scoreStr[0] + " " + scoreStr[1];
            Label l = new Label(s, skin);
            scoresTable.add(l);
            scoresTable.row();
        }

        layoutTable.row().height(Gdx.graphics.getHeight() - m.getHeight() * 2);

        ScrollPane scrollPane = new ScrollPane(scoresTable, skin);
        layoutTable.add(scrollPane);

        layoutTable.row();

        // Create back button
        Texture buttonTexture = new Texture(Gdx.files.internal("back.png"));
        TextureRegion buttonRegion = new TextureRegion(buttonTexture);
        ImageButtonStyle buttonStyle = new ImageButtonStyle(skin.get(ButtonStyle.class));
        buttonStyle.imageUp = new TextureRegionDrawable(buttonRegion);
        ImageButton backButton = new ImageButton(buttonStyle);
        layoutTable.add(backButton);

        // Back button
        backButton.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                menuStage.clear();
                leaderboardStage.clear();
                open();
                leaderboardOpen = false;
                Gdx.input.setInputProcessor(menuStage);
            }
        });
    }

    public boolean isOpen()
    {
        return menuStage != null;
    }

    public void dispose()
    {
        menuStage.dispose();
    }
}
