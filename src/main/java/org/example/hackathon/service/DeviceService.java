package org.example.hackathon.service;

import org.example.hackathon.model.Device;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class DeviceService {
    private List<Device> devices = new ArrayList<>(
            Arrays.asList(
                    new Device(1, "laptop", 35.5, "Dell", "img"),
                    new Device(2, "bluray player", 32.5, "Panasonic", "img"),
                    new Device(3, "CD player", 30.5, "Sony", "img")
            )
    );

    public List<Device> getDevices() {
        return devices;
    }

    public void addDevice(Device device){
        devices.add(device);
    }

    public void removeDevice(Long id){
        devices.removeIf(device -> device.getId() == id);
    }

    public void updateDevice(Device device){
        Device target = devices.stream().filter(device1 -> device1.getId() == device.getId()).findFirst().orElse(null);

        if (target == null){
            return;
        }

        target.setDeviceImage(device.getDeviceImage());
        target.setDeviceName(device.getDeviceName());
        target.setBrand(device.getBrand());
        target.setPrice(device.getPrice());
    }
}
