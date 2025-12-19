package edu.mce.aravindkumar.mobileshop.services;

import edu.mce.aravindkumar.mobileshop.models.Mobile;
import edu.mce.aravindkumar.mobileshop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices() {
        repo = new MobileRepository();
        scan = new Scanner(System.in);
        mobiles = repo.readMobiles();
    }

    public void showAllMobiles() {

        for (int index = 0; index < mobiles.size(); index++) {
            System.out.println(mobiles.get(index));
        }
    }
}