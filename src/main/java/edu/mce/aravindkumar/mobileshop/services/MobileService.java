package edu.mce.aravindkumar.mobileshop.services;

import edu.mce.aravindkumar.mobileshop.models.Mobile;
import edu.mce.aravindkumar.mobileshop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;

public class MobileService {

    private MobileRepository repo;
    private Scanner scan;

    public MobileService() {
        repo = new MobileRepository();
        scan = new Scanner(System.in);
    }

    // READ ALL
    public void readMobiles() {

        List<Mobile> mobiles = repo.readMobiles();

        System.out.printf(
                "%-10s%-15s%-25s%-10s%-15s%n",
                "Id", "Brand", "Model", "Year", "Price"
        );

        for (Mobile mobile : mobiles) {
            System.out.println(mobile);
        }
    }

    // CREATE
    public void createMobile() {

        Mobile mobile = new Mobile();

        System.out.print("Enter Mobile Brand: ");
        mobile.setBrand(scan.nextLine());

        System.out.print("Enter Mobile Model: ");
        mobile.setModel(scan.nextLine());

        System.out.print("Enter Mobile Year Launched: ");
        mobile.setYearLaunched(scan.nextInt());
        scan.nextLine();

        System.out.print("Enter Mobile Price: ");
        mobile.setPrice(scan.nextDouble());
        scan.nextLine();

        int rows = repo.createMobile(mobile);

        System.out.println(rows > 0
                ? "Mobile Created Successfully"
                : "Failed to create mobile");
    }

    // UPDATE
    public void updateMobile() {

        Mobile mobile = new Mobile();

        System.out.print("Enter Mobile ID to Update: ");
        mobile.setId(scan.nextLong());
        scan.nextLine();

        System.out.print("Enter New Brand: ");
        mobile.setBrand(scan.nextLine());

        System.out.print("Enter New Model: ");
        mobile.setModel(scan.nextLine());

        System.out.print("Enter New Year Launched: ");
        mobile.setYearLaunched(scan.nextInt());
        scan.nextLine();

        System.out.print("Enter New Price: ");
        mobile.setPrice(scan.nextDouble());
        scan.nextLine();

        int rows = repo.updateMobiles(mobile);

        System.out.println(rows > 0
                ? "Mobile Updated Successfully"
                : "Update Failed");
    }

    // DELETE
    public void deleteMobile() {

        System.out.print("Enter Mobile ID to Delete: ");
        Long id = scan.nextLong();
        scan.nextLine();

        int rows = repo.deleteMobiles(id);

        System.out.println(rows > 0
                ? "Mobile Deleted Successfully"
                : "Delete Failed");
    }
}
