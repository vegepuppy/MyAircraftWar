package edu.hitsz.item;

import edu.hitsz.basic.Constants;

public class BulletItem extends AbstractItem{

    public BulletItem(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public int getItemType() {
        return Constants.ItemType.BULLET;
    }
}
