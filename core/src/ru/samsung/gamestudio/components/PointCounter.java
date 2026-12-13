package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class PointCounter {

    int x, y;
    int maxPoints = 0;
    BitmapFont font;

    public PointCounter(int x, int y) {
        this.x = x;
        this.y = y;

        font = new BitmapFont();
        font.getData().setScale(5f);
        font.setColor(Color.WHITE);
    }

    public boolean isNewRecord(int countOfPoints) {
        if (countOfPoints > maxPoints) {
            maxPoints = countOfPoints;
            return true;
        }
        else {
            return false;
        }
    }

    public void draw(Batch batch, int countOfPoints) {
        font.draw(batch, "Score: " + countOfPoints, x, y);
    }

    public void draw(Batch batch, int countOfPoints, boolean isNewRecord) {
        if (isNewRecord) {
            font.draw(batch, "New record!", x, y + 100);
        } else {
            font.draw(batch, "Max: " + maxPoints, x, y + 100);
        }
        font.draw(batch, "Score: " + countOfPoints, x, y);
    }

    public void dispose() {
        font.dispose();
    }
}
