package com.daemon.main;

import com.daemon.var.__Int;

import java.awt.Color;


public class SnakeObject extends TileObject {
    public int speed, previousDirection;

    public SnakeObject(int __xLocation, int __yLocation, int __width, int __height, Color __color) {
        super(__xLocation, __yLocation, __width, __height, __color);
        xLocation = __xLocation;
        yLocation = __yLocation;
        width = __width;
        height = __height;
        color = __color;
        speed = __Int.SNAKE_SPEED;
        previousDirection = 0;
    }

    public static class Direction {
        public static final int UP = __Int.SNAKE_DIRECTION_KEYCODE__UP;
        public static final int DOWN = __Int.SNAKE_DIRECTION_KEYCODE__DOWN;
        public static final int LEFT = __Int.SNAKE_DIRECTION_KEYCODE__LEFT;
        public static final int RIGHT = __Int.SNAKE_DIRECTION_KEYCODE__RIGHT;
    }

    public void move(int direction) {
        if(direction == Direction.UP) {
            this.yLocation -= __Int.TILE_STEP;
        } else if(direction == Direction.DOWN) {
            this.yLocation += __Int.TILE_STEP;
        } else if(direction == Direction.LEFT) {
            this.xLocation -= __Int.TILE_STEP;
        } else if(direction == Direction.RIGHT) {
            this.xLocation += __Int.TILE_STEP;
        } else {}
        previousDirection = direction;
        setBounds(this.xLocation, this.yLocation, this.width, this.height);
    }

    public void addTile() {
        
    }
}