package edu.mce.aravindkumar.mobileshop.models;

public class Mobile {

    private Long id;
    private String brand;
    private String model;
    private int yearLaunched;
    private double price;

    // No-arg constructor
    public Mobile() {
    }

    // Parameterized constructor
    public Mobile(Long id, String brand, String model, int yearLaunched, double price) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.yearLaunched = yearLaunched;
        this.price = price;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYearLaunched() {
        return yearLaunched;
    }

    public void setYearLaunched(int yearLaunched) {
        this.yearLaunched = yearLaunched;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format(
                "%-10d%-15s%-25s%-10d%-15.2f",
                id, brand, model, yearLaunched, price
        );
    }
}
