package com.daemon.main;

import com.daemon.var.__Int;
import java.util.concurrent.ScheduledExecutorService;

public class CollisionHandler {
    public Boolean isFoodCollision, isGameAreaObjectCollision;

    public CollisionHandler() {
        isFoodCollision = false;
        isGameAreaObjectCollision = false;
    }
    
    public void compare(SnakeObject snakeObject, FoodObject foodObject, GameAreaObject gameAreaObject, ScheduledExecutorService animate) {
        if((snakeObject.xLocation + __Int.TILE_STEP == foodObject.xLocation && snakeObject.yLocation == foodObject.yLocation) || (snakeObject.xLocation == foodObject.xLocation + __Int.TILE_STEP && snakeObject.yLocation == foodObject.yLocation) || (snakeObject.xLocation == foodObject.xLocation && snakeObject.yLocation + __Int.TILE_STEP == foodObject.yLocation) || (snakeObject.xLocation == foodObject.xLocation && snakeObject.yLocation == foodObject.yLocation + __Int.TILE_STEP)) isFoodCollision = true;
        else if((snakeObject.xLocation + __Int.TILE_STEP == gameAreaObject.xLocation + __Int.GAME_WINDOW_WIDTH) || (snakeObject.xLocation < gameAreaObject.xLocation) || (snakeObject.yLocation + __Int.TILE_STEP > gameAreaObject.yLocation + __Int.GAME_WINDOW_HEIGHT - (__Int.TILE_STEP * 2)) || (snakeObject.yLocation < gameAreaObject.yLocation)) isGameAreaObjectCollision = true;

        if(isFoodCollision) {
            snakeObject.addTile();
            foodObject.next();
            isFoodCollision = !isFoodCollision;
        }
        
        if(isGameAreaObjectCollision) animate.shutdown();
    }
}
