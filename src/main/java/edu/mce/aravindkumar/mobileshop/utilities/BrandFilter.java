package edu.mce.aravindkumar.mobileshop.utilities;

import edu.mce.aravindkumar.mobileshop.models.Mobile;
import java.util.function.Predicate;

public class BrandFilter implements Predicate<Mobile> {

    private String brand;

    public BrandFilter(String brand) {
        this.brand = brand;
    }

    @Override
    public boolean test(Mobile mobile) {
        if (mobile == null || mobile.getBrand() == null) {
            return false;
        }
        // EXCLUDE Samsung
        return !mobile.getBrand().equalsIgnoreCase(brand);
    }
}
