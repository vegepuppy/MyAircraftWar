package edu.hitsz.factory;

import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

/**
 * 简单方法模式的子弹工厂
 */
public class BulletFactory {
    
    public HeroBullet createHeroBullet(int locationX, int locationY, int speedX, int speedY, int power){
        return new HeroBullet(locationX, locationY, speedX, speedY, power);
    }

    public EnemyBullet createEnemyBullet(int locationX, int locationY, int speedX, int speedY, int power){
        return new EnemyBullet(locationX, locationY, speedX, speedY, power);
    }
}
