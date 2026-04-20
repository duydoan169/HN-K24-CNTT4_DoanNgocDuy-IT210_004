package org.example.hackathon.controller;

import jakarta.validation.Valid;
import org.example.hackathon.dto.DeviceDTO;
import org.example.hackathon.model.Device;
import org.example.hackathon.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @GetMapping("/devices")
    public String deviceList(Model model){
        model.addAttribute("devices", deviceService.getDevices());
        return "device-list";
    }

    @GetMapping("/device/add")
    public String addForm(Model model){
        model.addAttribute("device", new DeviceDTO());
        model.addAttribute("actionPath", "/device/create");
        return "add-form";
    }

    @PostMapping("device/create")
    public String createDevice(@Valid @ModelAttribute("device") DeviceDTO dto,
                               BindingResult result, Model model, RedirectAttributes ra){
        if (result.hasErrors()){
            return "add-form";
        }

        deviceService.addDevice(new Device(
                dto.getId(),
                dto.getDeviceName(),
                dto.getPrice(),
                dto.getBrand(),
                uploadFile(dto.getDeviceImage(), result)
        ));

        ra.addFlashAttribute("success", true);
        return "redirect:/device-list";
    }

    public String uploadFile(MultipartFile file, BindingResult result){
        String path = "C:\\Users\\Admin\\OneDrive\\Documents\\studies\\intellij(Java_Web_Application)\\hackathon\\src\\main\\webapp\\images";

        if(file.isEmpty()){
            return "";
        }

        String filename = file.getOriginalFilename();
        File convert = new File(path + "\\" + filename);

        try{
            file.transferTo(convert);
        }catch (IOException e){
            result.rejectValue("deviceImage", null, "Dang anh that bai");
        }
        return "/images/" + filename;
    }

    @GetMapping("/device/delete/${id}")
    public String deleteDevice(@PathVariable Long id){
        deviceService.removeDevice(id);
        return "redirect:/device-list";
    }
}
