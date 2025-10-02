package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.factory.*;
import edu.hitsz.item.AbstractItem;

import java.util.LinkedList;
import java.util.List;

public class BossEnemy extends AbstractEnemy{
    //子弹数量
    private int shootNum = 20;
    //子弹伤害
    private int power = 30;
    //子弹方向
    private int direction = 0;
    //工厂
    private static BulletFactory bulletFactory;
    private static ItemFactory bloodItemFactory;
    private static ItemFactory bulletItemFactory;
    private static ItemFactory bombItemFactory;

    public BossEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.score = 0;
        bulletFactory = new BulletFactory();
        bulletItemFactory = new BulletItemFactory();
        bloodItemFactory = new BloodItemFactory();
        bombItemFactory = new BombItemFactory();
    }

    @Override
    public List<AbstractItem> dropItems() {
        List<AbstractItem> items = new LinkedList<>();
        items.add(bloodItemFactory.createItem(this.getLocationX()-20,this.getLocationY(),0,10));
        items.add(bulletItemFactory.createItem(this.getLocationX()+20,this.getLocationY(),0,10));
        items.add(bombItemFactory.createItem(this.getLocationX(),this.getLocationY(),0,10));
        return items;
    }

    @Override
    public List<BaseBullet> shoot() {
        //todo: 难度封装
        List<BaseBullet> res = new LinkedList<>();
        int x = this.getLocationX();
        int y = this.getLocationY();
        int speedX = 0;
        int speedY = 0;
        BaseBullet bullet;
        int x_diff,y_diff;
        double step = 2*Math.PI/shootNum;
        for(int i = 0; i<shootNum; i++){
            x_diff= (int)(Math.round(100*Math.cos(i * step)));
            y_diff= (int)(Math.round(100*Math.sin(i * step)));
            bullet = bulletFactory.createEnemyBullet(
                    x+x_diff,
                    y+y_diff,
                    speedX+x_diff/20,
                    speedY+y_diff/20,
                    power);
            res.add(bullet);
        }
        return res;
    }
}
