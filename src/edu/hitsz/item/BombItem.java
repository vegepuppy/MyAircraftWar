package edu.hitsz.item;

import edu.hitsz.basic.Constants;

public class BombItem extends AbstractItem{

    public BombItem(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public int getItemType() {
        return Constants.ItemType.BOMB;
    }
}
