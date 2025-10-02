package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.item.AbstractItem;

import java.util.List;

/**
 * 普通敌机
 * 不可射击
 */
public class MobEnemy extends AbstractEnemy {
    /**
     * @param locationX 敌机位置x坐标
     * @param locationY 敌机位置y坐标
     * @param speedX 敌机速度X
     * @param speedY 敌机速度Y
     * @param hp    初始生命值
     */
    public MobEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.score = 10;
    }

    @Override
    public List<AbstractItem> dropItems() {
        return List.of();
    }

    @Override
    public List<BaseBullet> shoot() {
        return List.of();
    }
}
