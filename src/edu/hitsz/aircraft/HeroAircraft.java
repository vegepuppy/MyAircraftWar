package edu.hitsz.aircraft;

import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.basic.Constants;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.item.AbstractItem;
import edu.hitsz.strategy.CircleShoot;
import edu.hitsz.strategy.SpreadShoot;
import edu.hitsz.strategy.StraightShoot;

import java.util.LinkedList;
import java.util.List;

/**
 * 英雄飞机，游戏玩家操控
 * @author hitsz
 */
public class HeroAircraft extends AbstractAircraft {

    /**攻击方式 */

    /**
     * 单例模式的实例，数值参考原来game的地方
     */
    private static final HeroAircraft instance = new HeroAircraft(Main.WINDOW_WIDTH / 2,
            Main.WINDOW_HEIGHT - ImageManager.HERO_IMAGE.getHeight() ,
            0, 0, 1000);

    /**
     * @param locationX 英雄机位置x坐标
     * @param locationY 英雄机位置y坐标
     * @param speedX 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param speedY 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param hp    初始生命值
     */
    private HeroAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.shootNum = 1;
        this.direction = -1;
        this.power = 30;
        setShootStrategy(new StraightShoot());
    }

    //
    public static HeroAircraft getInstance() {
        return instance;
    }

    @Override
    public void forward() {
        // 英雄机由鼠标控制，不通过forward函数移动
    }

    public void itemActive(AbstractItem item){
        switch (item.getItemType()){
            case Constants.ItemType.BLOOD:
                //todo: 可能要封装成难度相关常量，可能要封装成函数
                this.decreaseHp(-50);
                break;
            case Constants.ItemType.BOMB:
                bombActive();
                break;
            case Constants.ItemType.BULLET:
                bulletActive();
                break;
            case Constants.ItemType.BULLETPLUS:
                bulletPlusActive();
                break;
        }
    }

    private void bulletActive() {
        this.shootNum = 5;
        setShootStrategy(new SpreadShoot());
    }

    private void bulletPlusActive(){
        this.shootNum = 15;
        setShootStrategy(new CircleShoot());
    }

    private void bombActive() {
        System.out.println("BombSupply active!");
    }
}
