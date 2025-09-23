package edu.hitsz.factory;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.AbstractEnemy;
import edu.hitsz.item.AbstractItem;
import edu.hitsz.item.BloodItem;
import edu.hitsz.item.BombItem;
import edu.hitsz.item.BulletItem;

public interface ItemFactory {
    public AbstractItem createItem(int locationX, int locationY, int speedX, int speedY);
}
