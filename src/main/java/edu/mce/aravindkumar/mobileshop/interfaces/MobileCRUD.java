package edu.mce.aravindkumar.mobileshop.interfaces;

import edu.mce.aravindkumar.mobileshop.models.Mobile;
import java.util.List;

public interface MobileCRUD {

    int createMobile(Mobile mobile);
    List<Mobile> readMobiles();
    int updateMobiles(Mobile mobile);
    int deleteMobiles(Long id);
    Mobile readMobile(Long id);
}
