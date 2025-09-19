package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.factory.BulletFactory;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * 精英敌机
 * 可发射子弹
 * 子弹速度基准暂定与飞机速度相等
 */
public class EliteMobEnemy extends AbstractMobEnemy{
    //TODO:将各类数值改成非硬编码，以便调整难度

    //子弹一次发射数量
    private int shootNum = 1;
    //子弹伤害
    private int power = 30;
    //子弹方向
    private int direction = 1;
    //子弹工厂
    private BulletFactory bulletFactory;

    /**
     * @param locationX 精英位置x坐标
     * @param locationY 精英位置y坐标
     * @param speedX 精英基准速度，也是子弹基准速度
     * @param speedY 精英基准速度，也是子弹基准速度
     * @param hp    初始生命值
     */
    public EliteMobEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        BulletFactory bulletFactory = new BulletFactory();
    }

    @Override
    /**
     * 通过射击产生子弹
     * @return 射击出的子弹List
     */
    public List<BaseBullet> shoot() {
        List<BaseBullet> res = new LinkedList<BaseBullet>();
        int x = this.getLocationX();
        int y = this.getLocationY()+direction*2;
        int speedX = 0;
        int speedY = this.getSpeedY()+direction*5;
        BaseBullet bullet;
        for(int i = 0; i<shootNum; i++){
            bullet = bulletFactory.createEnemyBullet(x+(i*2 - shootNum + 1)*10,y,speedX,speedY,power);
            res.add(bullet);
        }
        return res;
    }
}
