package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.item.AbstractItem;

import java.util.List;


public abstract class AbstractEnemy extends AbstractAircraft {
    protected int score;

    public AbstractEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.direction = 1;
    }

    @Override
    public void forward() {
        super.forward();
        // 判定 y 轴向下飞行出界
        if (locationY >= Main.WINDOW_HEIGHT ) {
            vanish();
        }
    }



    public abstract List<AbstractItem> dropItems();

    public int getScore() {
        return score;
    }
}
