package edu.hitsz.factory;

import edu.hitsz.aircraft.EliteMobEnemy;
import edu.hitsz.aircraft.NormalMobEnemy;

/**
 * 简单方法模式的敌机工厂
 */
public class MobEnemyFactory {
    public NormalMobEnemy createNormalMobEnemy(int locationX, int locationY, int speedX, int speedY, int hp){
        return new NormalMobEnemy(locationX, locationY, speedX, speedY, hp);
    }

    public EliteMobEnemy createEliteMobEnemy(int locationX, int locationY, int speedX, int speedY, int hp){
        return new EliteMobEnemy(locationX, locationY, speedX, speedY, hp);
    }
}
