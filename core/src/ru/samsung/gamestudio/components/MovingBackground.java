package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import ru.samsung.gamestudio.MyGdxGame;

public class MovingBackground {

    Texture texture;

    float texture1X, texture2X;
    int speed = 4;

    public MovingBackground(String pathToTexture) {
        texture1X = 0;
        texture2X = MyGdxGame.SCR_WIDTH;
        texture = new Texture(pathToTexture);
    }

    public void increaseSpeed() {
        speed += 1;
    }

    public void resetSpeed() {
        speed = 4;
    }
    public void move(float delta) {
        float step = speed * delta * 60f;
        texture1X -= step;
        texture2X -= step;

        if (texture1X <= -MyGdxGame.SCR_WIDTH) {
            texture1X = texture2X + MyGdxGame.SCR_WIDTH;
        }
        if (texture2X <= -MyGdxGame.SCR_WIDTH) {
            texture2X = texture1X + MyGdxGame.SCR_WIDTH;
        }
    }

    public void draw(Batch batch) {
        batch.draw(texture, texture1X, 0, MyGdxGame.SCR_WIDTH + 2, MyGdxGame.SCR_HEIGHT);
        batch.draw(texture, texture2X, 0, MyGdxGame.SCR_WIDTH + 2, MyGdxGame.SCR_HEIGHT);
    }

    public void dispose() {
        texture.dispose();
    }

}