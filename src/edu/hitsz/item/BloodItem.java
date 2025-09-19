package edu.hitsz.item;

import edu.hitsz.basic.Constants;

public class BloodItem extends AbstractItem{
    public BloodItem(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public int getItemType() {
        return Constants.ItemType.BLOOD;
    }
}
