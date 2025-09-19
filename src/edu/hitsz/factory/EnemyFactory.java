package edu.hitsz.factory;

import edu.hitsz.aircraft.EliteEnemy;
import edu.hitsz.aircraft.MobEnemy;

/**
 * 简单方法模式的敌机工厂
 */
public class EnemyFactory {
    public MobEnemy createMobEnemy(int locationX, int locationY, int speedX, int speedY, int hp){
        return new MobEnemy(locationX, locationY, speedX, speedY, hp);
    }

    public EliteEnemy createEliteEnemy(int locationX, int locationY, int speedX, int speedY, int hp){
        return new EliteEnemy(locationX, locationY, speedX, speedY, hp);
    }
}
