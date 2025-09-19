package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;

import java.util.List;

/**
 * 普通敌机
 * 不可射击
 */
public class NormalMobEnemy extends AbstractMobEnemy{
    /**
     * @param locationX 敌机位置x坐标
     * @param locationY 敌机位置y坐标
     * @param speedX 敌机速度X
     * @param speedY 敌机速度Y
     * @param hp    初始生命值
     */
    public NormalMobEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
    }

    @Override
    public List<BaseBullet> shoot() {
        return List.of();
    }
}
