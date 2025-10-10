package edu.hitsz.factory;

import edu.hitsz.item.AbstractItem;
import edu.hitsz.item.BulletItem;
import edu.hitsz.item.BulletPlusItem;

public class BulletPlusItemFactory implements ItemFactory{
    @Override
    public AbstractItem createItem(int locationX, int locationY, int speedX, int speedY) {
        return new BulletPlusItem(locationX, locationY, speedX, speedY);
    }
}
