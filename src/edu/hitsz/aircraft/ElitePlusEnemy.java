package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.factory.*;
import edu.hitsz.item.AbstractItem;
import edu.hitsz.strategy.SpreadShoot;

import java.util.LinkedList;
import java.util.List;

public class ElitePlusEnemy extends AbstractEnemy{

    //工厂
    private static ItemFactory bloodItemFactory;
    private static ItemFactory bulletItemFactory;
    private static ItemFactory bombItemFactory;

    public ElitePlusEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.score = 30;
        this.shootNum = 3;
        this.power = 30;
        bulletItemFactory = new BulletItemFactory();
        bloodItemFactory = new BloodItemFactory();
        bombItemFactory = new BombItemFactory();
        setShootStrategy(new SpreadShoot());
    }

    @Override
    public List<AbstractItem> dropItems() {
        //todo: 难度封装
        List<AbstractItem> items = new LinkedList<>();
        double random = Math.random();
        if(random < 1.0/3) {
            items.add(bloodItemFactory.createItem(this.getLocationX(),this.getLocationY(),0,this.getSpeedY()));
        }else if(random < 2.0/3) {
            items.add(bombItemFactory.createItem(this.getLocationX(),this.getLocationY(),0,this.getSpeedY()));
        }else{
            items.add(bulletItemFactory.createItem(this.getLocationX(),this.getLocationY(),0,this.getSpeedY()));
        }
        return items;
    }

}
