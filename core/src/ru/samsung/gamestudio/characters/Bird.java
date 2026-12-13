package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {

    public int x;
    public float y;
    public int width, height;

    int speed;
    float velocityY = 0;
    final float gravity = 0.55f;
    final float jumpImpulse = 11f;

    int frameCounter;
    int frameMultiplier = 10;
    Texture[] framesArray;

    public Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;
        frameCounter = 0;

        framesArray = new Texture[]{
                new Texture("birdTiles/bird0.png"),
                new Texture("birdTiles/bird1.png"),
                new Texture("birdTiles/bird2.png"),
                new Texture("birdTiles/bird1.png"),
        };
    }

    public void increaseSpeed() {
        if (frameMultiplier > 2) {
            frameMultiplier -= 1;
            frameCounter = 0;
        }
    }
    public void resetSpeed() {
        frameMultiplier = 10;
        frameCounter = 0;
    }
    public void setY(int y) {
        this.y = y;
        this.velocityY = 0; // сбрасываем скорость падения при рестарте
    }

    public void onClick() {
        velocityY = jumpImpulse;
    }

    public void fly(float delta) {
        float timeScale = delta * 60f;
        velocityY -= gravity * timeScale;
        y += velocityY * timeScale;
    }

    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > SCR_HEIGHT) return false;
        return true;
    }

    public void draw(Batch batch) {
        int frameMultiplier = 10;
        batch.draw(framesArray[frameCounter / frameMultiplier], x, y, width, height);
        if (frameCounter++ == framesArray.length * frameMultiplier - 1) frameCounter = 0;
    }

    public void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
    }

}
