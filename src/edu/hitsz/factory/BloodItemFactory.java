package edu.hitsz.factory;

import edu.hitsz.item.AbstractItem;
import edu.hitsz.item.BloodItem;

public class BloodItemFactory implements ItemFactory {
    @Override
    public AbstractItem createItem(int locationX, int locationY, int speedX, int speedY) {
        return new BloodItem(locationX, locationY, speedX, speedY);
    }
}
