package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Tube {

    Texture textureUpperTube;
    Texture textureDownTube;

    Random random;

    float x;
    int gapY;
    int distanceBetweenTubes;

    boolean isPointReceived;

    int speed = 7;
    float verticalSpeed = 0;
    int direction = 1;
    final int width = 200;
    final int height = 700;
    int gapHeight = 400;
    int padding = 100;

    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();

        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;

        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");

        isPointReceived = false;
    }

    public void increaseSpeed() {
        speed += 1;
    }

    public void enableFloating() {verticalSpeed += 1.5f;}
    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move(float delta) {
        x -= speed * delta * 60f;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
        if (verticalSpeed > 0) {
            gapY += direction * verticalSpeed * delta * 60f;

            int minGapY = gapHeight / 2 + padding;
            int maxGapY = SCR_HEIGHT - (gapHeight / 2 + padding);

            if (gapY >= maxGapY) {
                gapY = maxGapY;
                direction = -1;
            } else if (gapY <= minGapY) {
                gapY = minGapY;
                direction = 1;
            }
        }

    }

    public boolean isHit(Bird bird) {
        int hitPadding = 30;

        // down tube collision
        if (bird.y + hitPadding <= gapY - gapHeight / 2
                && bird.x + bird.width - hitPadding >= x
                && bird.x + hitPadding <= x + width)
            return true;

        // upper tube collision
        if (bird.y + bird.height - hitPadding >= gapY + gapHeight / 2
                && bird.x + bird.width - hitPadding >= x
                && bird.x + hitPadding <= x + width)
            return true;

        return false;
    }

    public boolean needAddPoint(Bird bird) {
        return !isPointReceived && bird.x > x + width;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }
}
