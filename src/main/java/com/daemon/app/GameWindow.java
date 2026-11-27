package com.daemon.app;

import com.daemon.var.__String;
import com.daemon.var.__Int;

import com.daemon.main.GameAreaObject;
import com.daemon.main.SnakeObject;
import com.daemon.main.FoodObject;
import com.daemon.main.TileObject;
import com.daemon.main.CollisionHandler;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JFrame;
import java.util.ArrayList;
import java.awt.Color;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class GameWindow extends JFrame implements KeyListener  {
    public int width, height;
    public String gameTitle;

    public GameAreaObject gameAreaObject;
    public SnakeObject snakeObject;
    public FoodObject foodObject;
    public CollisionHandler collisionHandler;

    public ArrayList<TileObject> gameObjects;

    public static ScheduledExecutorService animate;

    public Boolean paused;

    public GameWindow(int __width, int __height) {
        width = __width;
        height = __height;
        paused = false;
        gameTitle = __String.GAME_TITLE;
        gameObjects = new ArrayList<TileObject>();
        gameAreaObject = new GameAreaObject(__Int.GAME_AREA_OBJECT_START_X_LOCATION, __Int.GAME_AREA_OBJECT_START_Y_LOCATION, __Int.GAME_AREA_OBJECT_WIDTH, __Int.GAME_AREA_OBJECT_HEIGHT, Color.RED);
        snakeObject = new SnakeObject(__Int.SNAKE_OBJECT_START_X_LOCATION, __Int.SNAKE_OBJECT_START_Y_LOCATION, __Int.SNAKE_OBJECT_WIDTH, __Int.SNAKE_OBJECT_HEIGHT, Color.PINK);
        foodObject = new FoodObject(__Int.FOOD_OBJECT_START_X_LOCATION, __Int.FOOD_OBJECT_START_Y_LOCATION, __Int.FOOD_OBJECT_WIDTH, __Int.FOOD_OBJECT_HEIGHT, Color.GREEN);
        collisionHandler = new CollisionHandler();
        animate = Executors.newSingleThreadScheduledExecutor();

        gameObjects.add(snakeObject);
        gameObjects.add(foodObject);
        gameObjects.add(gameAreaObject);

        super.addKeyListener(this);
        super.setFocusable(true);
        super.requestFocusInWindow();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        ArrayList<Integer> snakeDirections = new ArrayList<>(List.of(SnakeObject.Direction.UP, SnakeObject.Direction.DOWN, SnakeObject.Direction.LEFT, SnakeObject.Direction.RIGHT));

        int newDirection = e.getKeyCode();

        if(e.getKeyCode() == __Int.SPACE_BAR_KEY) {
            if(paused == false) {
                animate.shutdown();
                paused = !paused;
            } else {
                // animate.start
            }
        }

        if(snakeDirections.contains(newDirection) && newDirection != snakeObject.previousDirection) {

            if(snakeObject.previousDirection != 0) {
                animate.shutdown();
                animate = Executors.newSingleThreadScheduledExecutor();
            }

            if((newDirection == __Int.SNAKE_DIRECTION_KEYCODE__RIGHT && snakeObject.previousDirection == __Int.SNAKE_DIRECTION_KEYCODE__LEFT) || (newDirection == __Int.SNAKE_DIRECTION_KEYCODE__LEFT && snakeObject.previousDirection == __Int.SNAKE_DIRECTION_KEYCODE__RIGHT) || (newDirection == __Int.SNAKE_DIRECTION_KEYCODE__UP && snakeObject.previousDirection == __Int.SNAKE_DIRECTION_KEYCODE__DOWN) || (newDirection == __Int.SNAKE_DIRECTION_KEYCODE__DOWN && snakeObject.previousDirection == __Int.SNAKE_DIRECTION_KEYCODE__UP)) {
                System.out.println("invalid move...");
            } else {
                animate.scheduleAtFixedRate(() -> {
                    snakeObject.move(newDirection);
                    collisionHandler.compare(snakeObject, foodObject, gameAreaObject, animate);
                    //SwingUtilities.invokeLater(() -> update());
                    update();
                }, 0, snakeObject.speed, TimeUnit.MILLISECONDS);
            }
            
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public void init() {
        setTitle(gameTitle);
        setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);
        drawGameObjects();
        setVisible(true);
    }

    public void drawGameObjects() {
        int zIndex = 0;
        for(TileObject object : gameObjects) {
            getContentPane().add(object);
            getContentPane().setComponentZOrder(object, zIndex);
            zIndex++;
        }
    }

    public void removeGameObjects() {
        for(TileObject object : gameObjects) {
            getContentPane().remove(object);
        }
    }

    public void update() {
        removeGameObjects();
        repaint();
        drawGameObjects();
        repaint();
    }
}