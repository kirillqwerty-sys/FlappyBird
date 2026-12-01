package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import ru.samsung.gamestudio.MyGdxGame;

public class Bird {

    private int x, y;
    private int width, height;

    private int speed;
    private int jumpHeight;
    private final int maxHeightOfJump = 90;
    private boolean jump;

    private int frameCounter;
    private Texture[] framesArray;


    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setY(int y) {
        this.y = y;
    }




    public boolean isInField(){
        if (y + height < 0) return false;
        if (y > MyGdxGame.SCR_HEIGHT) return false;
        return true;
    }





    public Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;
        frameCounter = 0;

        framesArray = new Texture[]{
                new Texture("BirdTiles/bird0.png"),
                new Texture("BirdTiles/bird1.png"),
                new Texture("BirdTiles/bird2.png"),
                new Texture("BirdTiles/bird1.png"),
        };
    }

    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
    }

    public void fly() {
        if (y >= jumpHeight) {
            jump = false;
        }

        if (jump) {
            y += speed;
        } else {
            y -= speed;
        }
    }

    public void draw(Batch batch) {
        int frameMultiplier = 10;

        batch.draw(framesArray[frameCounter / frameMultiplier], x, y, width, height);

        frameCounter++;
        if (frameCounter == framesArray.length * frameMultiplier) {
            frameCounter = 0;
        }
    }

    public void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
    }
}
