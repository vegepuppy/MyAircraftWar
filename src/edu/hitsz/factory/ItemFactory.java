package edu.hitsz.factory;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.item.AbstractItem;
import edu.hitsz.item.BloodItem;
import edu.hitsz.item.BombItem;
import edu.hitsz.item.BulletItem;

public class ItemFactory {

    public BloodItem createBloodItem(int locationX, int locationY, int speedX, int speedY){
        return new BloodItem(locationX, locationY, speedX, speedY);
    }

    public BombItem createBombItem(int locationX, int locationY, int speedX, int speedY){
        return new BombItem(locationX, locationY, speedX, speedY);
    }

    public BulletItem createBulletItem(int locationX, int locationY, int speedX, int speedY) {
        return new BulletItem(locationX, locationY, speedX, speedY);
    }
}
