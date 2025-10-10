package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.factory.*;
import edu.hitsz.item.AbstractItem;
import edu.hitsz.strategy.CircleShoot;

import java.util.LinkedList;
import java.util.List;

public class BossEnemy extends AbstractEnemy{
    //子弹伤害
    private int power = 30;
    //工厂
    private static BulletFactory bulletFactory;
    private static ItemFactory bloodItemFactory;
    private static ItemFactory bulletItemFactory;
    private static ItemFactory bombItemFactory;

    public BossEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.shootNum = 20;
        this.score = 0;
        this.power = 30;
        bulletItemFactory = new BulletItemFactory();
        bloodItemFactory = new BloodItemFactory();
        bombItemFactory = new BombItemFactory();
        setShootStrategy(new CircleShoot());
    }

    @Override
    public List<AbstractItem> dropItems() {
        List<AbstractItem> items = new LinkedList<>();
        items.add(bloodItemFactory.createItem(this.getLocationX()-20,this.getLocationY(),0,10));
        items.add(bulletItemFactory.createItem(this.getLocationX()+20,this.getLocationY(),0,10));
        items.add(bombItemFactory.createItem(this.getLocationX(),this.getLocationY(),0,10));
        return items;
    }
}
