package org.example.hackathon.model;

public class Device {
    private long Id;
    private String deviceName;
    private String brand;
    private double price;
    private String deviceImage;

    public Device(long id, String deviceName, double price, String brand, String deviceImage) {
        Id = id;
        this.deviceImage = deviceImage;
        this.price = price;
        this.brand = brand;
        this.deviceName = deviceName;
    }

    public Device() {
    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDeviceImage() {
        return deviceImage;
    }

    public void setDeviceImage(String deviceImage) {
        this.deviceImage = deviceImage;
    }
}
