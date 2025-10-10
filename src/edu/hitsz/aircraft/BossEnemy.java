package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.factory.*;
import edu.hitsz.item.AbstractItem;
import edu.hitsz.item.BulletPlusItem;
import edu.hitsz.strategy.CircleShoot;

import java.util.LinkedList;
import java.util.List;

public class BossEnemy extends AbstractEnemy{
    //工厂
    private static ItemFactory bloodItemFactory;
    private static ItemFactory bulletItemFactory;
    private static ItemFactory bombItemFactory;
    private static ItemFactory bulletPlusItemFactory;

    public BossEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.shootNum = 20;
        this.score = 0;
        this.power = 30;
        bulletItemFactory = new BulletItemFactory();
        bloodItemFactory = new BloodItemFactory();
        bombItemFactory = new BombItemFactory();
        bulletPlusItemFactory = new BulletPlusItemFactory();
        setShootStrategy(new CircleShoot());
    }

    @Override
    public List<AbstractItem> dropItems() {
        List<AbstractItem> items = new LinkedList<>();
        items.add(bloodItemFactory.createItem(this.getLocationX()-60,this.getLocationY(),0,10));
        items.add(bulletItemFactory.createItem(this.getLocationX()+30,this.getLocationY(),0,10));
        items.add(bombItemFactory.createItem(this.getLocationX()+30,this.getLocationY(),0,10));
        items.add(bulletPlusItemFactory.createItem(this.getLocationX()+60,this.getLocationY(),0,10));
        return items;
    }
}
