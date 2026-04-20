package org.example.hackathon.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;
import org.springframework.web.multipart.MultipartFile;


public class DeviceDTO {

    private Long Id;

    @Length(min = 3, max = 100, message = "Tên thiết bị phải từ 3-100 ký tự")
    private String deviceName;

    @NotBlank(message = "Tên hãng không được để trống")
    private String brand;

    @Min(value = 1, message = "Giá phải trên 0")
    @Max(value = 10000, message = "Giá phải dưới 10000")
    private Double price;

    private MultipartFile deviceImage;

    public DeviceDTO(Long id, String deviceName, String brand, Double price, MultipartFile deviceImage) {
        Id = id;
        this.deviceName = deviceName;
        this.brand = brand;
        this.price = price;
        this.deviceImage = deviceImage;
    }

    public DeviceDTO() {
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public @Length(min = 3, max = 100, message = "Tên thiết bị phải từ 3-100 ký tự") String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(@Length(min = 3, max = 100, message = "Tên thiết bị phải từ 3-100 ký tự") String deviceName) {
        this.deviceName = deviceName;
    }

    public @NotBlank(message = "Tên hãng không được để trống") String getBrand() {
        return brand;
    }

    public void setBrand(@NotBlank(message = "Tên hãng không được để trống") String brand) {
        this.brand = brand;
    }

    public @Min(value = 1, message = "Giá phải trên 0") @Max(value = 10000, message = "Giá phải dưới 10000") Double getPrice() {
        return price;
    }

    public void setPrice(@Min(value = 1, message = "Giá phải trên 0") @Max(value = 10000, message = "Giá phải dưới 10000") Double price) {
        this.price = price;
    }

    public MultipartFile getDeviceImage() {
        return deviceImage;
    }

    public void setDeviceImage(MultipartFile deviceImage) {
        this.deviceImage = deviceImage;
    }
}
