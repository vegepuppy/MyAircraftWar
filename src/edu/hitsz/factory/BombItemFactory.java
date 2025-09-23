package edu.hitsz.factory;

import edu.hitsz.item.AbstractItem;
import edu.hitsz.item.BombItem;
import edu.hitsz.item.BulletItem;

public class BombItemFactory implements ItemFactory{
    @Override
    public AbstractItem createItem(int locationX, int locationY, int speedX, int speedY) {
        return new BombItem(locationX, locationY, speedX, speedY);
    }
}
