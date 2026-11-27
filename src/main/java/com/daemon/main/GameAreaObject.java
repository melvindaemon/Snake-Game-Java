package com.daemon.main;

import java.awt.Color;

public class GameAreaObject extends TileObject {
    public GameAreaObject(int __xLocation, int __yLocation, int __width, int __height, Color __color) {
        super(__xLocation, __yLocation, __width, __height, __color);
        xLocation = __xLocation;
        yLocation = __yLocation;
        width = __width;
        height = __height;
        color = __color;
    }
}
