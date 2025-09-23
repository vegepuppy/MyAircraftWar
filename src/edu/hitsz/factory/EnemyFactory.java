package edu.hitsz.factory;

import edu.hitsz.aircraft.AbstractEnemy;
import edu.hitsz.aircraft.EliteEnemy;
import edu.hitsz.aircraft.MobEnemy;

/**
 * 简单方法模式的敌机工厂
 */
public interface EnemyFactory {
    public abstract AbstractEnemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp);
}
