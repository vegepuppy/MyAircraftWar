package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.factory.*;
import edu.hitsz.item.AbstractItem;

import java.util.LinkedList;
import java.util.List;

public class ElitePlusEnemy extends AbstractEnemy{
    //子弹一次发射数量
    private int shootNum = 3;
    //子弹伤害
    private int power = 30;
    //子弹方向
    private int direction = 1;
    //工厂
    private static BulletFactory bulletFactory;
    private static ItemFactory bloodItemFactory;
    private static ItemFactory bulletItemFactory;
    private static ItemFactory bombItemFactory;

    public ElitePlusEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.score = 30;
        bulletFactory = new BulletFactory();
        bulletItemFactory = new BulletItemFactory();
        bloodItemFactory = new BloodItemFactory();
        bombItemFactory = new BombItemFactory();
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

    @Override
    public List<BaseBullet> shoot() {
        //todo: 难度封装
        List<BaseBullet> res = new LinkedList<>();
        int x = this.getLocationX();
        int y = this.getLocationY()+direction*2;
        int speedX = 0;
        int speedY = this.getSpeedY()+direction*5;
        BaseBullet bullet;
        for(int i = 0; i<shootNum; i++){
            bullet = bulletFactory.createEnemyBullet(x+(i*2 - shootNum + 1)*10,y,speedX+(i*2-shootNum+1),speedY,power);

            res.add(bullet);
        }
        return res;
    }
}
