package edu.mce.aravindkumar.mobileshop.utilities;

import edu.mce.aravindkumar.mobileshop.models.Mobile;
import java.util.function.Predicate;

public class PriceFilter implements Predicate<Mobile> {

    private double minPrice;
    private double maxPrice;

    public PriceFilter(double minPrice, double maxPrice) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    @Override
    public boolean test(Mobile mobile) {
        if (mobile == null) {
            return false;
        }
        return mobile.getPrice() >= minPrice
                && mobile.getPrice() <= maxPrice;
    }
}
