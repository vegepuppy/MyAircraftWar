package edu.hitsz.strategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.factory.BulletFactory;

import java.util.LinkedList;
import java.util.List;

public class SpreadShoot implements ShootStrategy{
    @Override
    public List<BaseBullet> executeShoot(AbstractAircraft aircraft) {
        //todo: 难度封装
        List<BaseBullet> res = new LinkedList<>();

        boolean isHero = aircraft instanceof HeroAircraft;

        int shootNum = aircraft.getShootNum();
        int direction = aircraft.getDirection();
        int power = aircraft.getPower();

        int x = aircraft.getLocationX();
        int y = aircraft.getLocationY()+direction*2;
        int speedX = 0;
        int speedY = aircraft.getSpeedY()+direction*5;

        BaseBullet bullet;

        for(int i = 0; i<shootNum; i++){
            if(isHero) {
                bullet = new HeroBullet(x + (i * 2 - shootNum + 1) * 10, y, speedX + (i * 2 - shootNum + 1), speedY, power);
            }else{
                bullet = new EnemyBullet(x + (i * 2 - shootNum + 1) * 10, y, speedX + (i * 2 - shootNum + 1), speedY, power);
            }
            res.add(bullet);
        }
        return res;
    }
}
