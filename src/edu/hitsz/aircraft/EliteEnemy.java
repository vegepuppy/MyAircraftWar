package edu.hitsz.aircraft;

import edu.hitsz.factory.*;
import edu.hitsz.item.AbstractItem;
import edu.hitsz.strategy.StraightShoot;

import java.util.LinkedList;
import java.util.List;

/**
 * 精英敌机
 * 可发射子弹
 * 子弹速度基准暂定与飞机速度相等
 */
public class EliteEnemy extends AbstractEnemy {
    //TODO:将各类数值改成非硬编码，以便调整难度
    //工厂
    private static ItemFactory bloodItemFactory;
    private static ItemFactory bulletItemFactory;
    private static ItemFactory bombItemFactory;
    private static ItemFactory bulletPlusItemFactory;

    /**
     * @param locationX 精英位置x坐标
     * @param locationY 精英位置y坐标
     * @param speedX 精英基准速度，也是子弹基准速度
     * @param speedY 精英基准速度，也是子弹基准速度
     * @param hp    初始生命值
     */
    public EliteEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        bloodItemFactory = new BloodItemFactory();
        bombItemFactory = new BombItemFactory();
        bulletItemFactory = new BulletItemFactory();
        bulletPlusItemFactory = new BulletPlusItemFactory();
        this.score = 20;
        this.shootNum = 1;
        this.power = 30;
        setShootStrategy(new StraightShoot());
    }

    @Override
    public List<AbstractItem> dropItems() {
        //todo: 难度封装
        List<AbstractItem> items = new LinkedList<>();
        double random = Math.random();
        if(random < 0.2) {
            items.add(bloodItemFactory.createItem(this.getLocationX(),this.getLocationY(),0,this.getSpeedY()));
        }else if(random < 0.4) {
            items.add(bombItemFactory.createItem(this.getLocationX(),this.getLocationY(),0,this.getSpeedY()));
        }else if(random < 0.6) {
            items.add(bulletItemFactory.createItem(this.getLocationX(),this.getLocationY(),0,this.getSpeedY()));
        }else if(random < 0.8) {
            items.add(bulletPlusItemFactory.createItem(this.getLocationX(),this.getLocationY(),0,this.getSpeedY()));
        }
        return items;
    }

}
