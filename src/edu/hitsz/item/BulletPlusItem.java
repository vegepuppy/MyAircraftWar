package edu.hitsz.item;

import edu.hitsz.basic.Constants;

public class BulletPlusItem extends AbstractItem{
    public BulletPlusItem(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public int getItemType() {
        return Constants.ItemType.BULLETPLUS;
    }
}
