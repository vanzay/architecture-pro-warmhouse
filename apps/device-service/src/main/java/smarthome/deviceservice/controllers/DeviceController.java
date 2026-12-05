package smarthome.deviceservice.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import smarthome.deviceservice.controllers.requests.AddDeviceRequest;
import smarthome.deviceservice.controllers.requests.UpdateDeviceRequest;
import smarthome.deviceservice.domain.Device;
import smarthome.deviceservice.services.DeviceService;

import java.util.List;

@RestController
@RequestMapping("/device")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;

    @GetMapping
    public List<Device> getDevices() {
        return deviceService.getDevices();
    }

    @GetMapping("/{id}")
    public Device getDevice(@PathVariable Long id) {
        return deviceService.getDevice(id);
    }

    @PostMapping
    public Device addDevice(@RequestBody AddDeviceRequest request) {
        return deviceService.addDevice(
                request.getSerialNumber(),
                request.getName(),
                request.getType(),
                request.getLocation(),
                request.getStatus()
        );
    }

    @PutMapping("/{id}")
    public Device updateDevice(@PathVariable Long id, @RequestBody UpdateDeviceRequest request) {
        return deviceService.updateDevice(
                id,
                request.getName(),
                request.getType(),
                request.getLocation(),
                request.getStatus()
        );
    }

    @DeleteMapping("/{id}")
    public void deleteDevice(@PathVariable Long id) {
        deviceService.deleteDevice(id);
    }
}
