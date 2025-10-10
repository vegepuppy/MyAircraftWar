package edu.hitsz.strategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class CircleShoot implements ShootStrategy{
    @Override
    public List<BaseBullet> executeShoot(AbstractAircraft aircraft) {
        List<BaseBullet> res = new LinkedList<>();

        boolean isHero = aircraft instanceof HeroAircraft;

        int shootNum = aircraft.getShootNum();
        int direction = aircraft.getDirection();
        int power = aircraft.getPower();

        int x = aircraft.getLocationX();
        int y = aircraft.getLocationY();
        int speedX = 0;
        int speedY = 0;

        int x_diff, y_diff;
        double step = 2*Math.PI/shootNum;

        BaseBullet bullet;
        for(int i = 0; i<shootNum; i++){
            x_diff= (int)(Math.round(100*Math.cos(i * step)));
            y_diff= (int)(Math.round(100*Math.sin(i * step)));
            if(isHero){
                bullet = new HeroBullet(
                        x+x_diff,
                        y+y_diff,
                        speedX+x_diff/20,
                        speedY+y_diff/20,
                        power);
            }else{
                bullet = new EnemyBullet(
                        x+x_diff,
                        y+y_diff,
                        speedX+x_diff/20,
                        speedY+y_diff/20,
                        power);
            }
            res.add(bullet);
        }
        return res;
    }
}
