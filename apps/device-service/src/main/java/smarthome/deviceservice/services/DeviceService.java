package smarthome.deviceservice.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import smarthome.deviceservice.domain.Device;
import smarthome.deviceservice.domain.DeviceRepository;
import smarthome.deviceservice.domain.DeviceStatus;
import smarthome.deviceservice.domain.DeviceType;
import smarthome.deviceservice.exceptions.DeviceNotFoundException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DeviceService {

    private final DeviceRepository deviceRepository;

    public List<Device> getDevices() {
        return deviceRepository.findAll();
    }

    public Device getDevice(Long id) {
        return deviceRepository.findById(id).orElseThrow(DeviceNotFoundException::new);
    }

    public Device addDevice(String serialNumber, String name, String type, String location, String status) {
        var id = System.currentTimeMillis(); // TODO
        var device = Device.builder()
                .id(id)
                .serialNumber(serialNumber)
                .name(name)
                .type(DeviceType.valueOf(type))
                .location(location)
                .status(DeviceStatus.valueOf(status))
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return deviceRepository.save(device);
    }

    public Device updateDevice(Long id, String name, String type, String location, String status) {
        var device = deviceRepository.findById(id).orElseThrow(DeviceNotFoundException::new);
        if (name != null && !name.isEmpty()) {
            device.setName(name);
        }
        if (type != null && !type.isEmpty()) {
            device.setType(DeviceType.valueOf(type));
        }
        if (location != null && !location.isEmpty()) {
            device.setLocation(location);
        }
        if (status != null && !status.isEmpty()) {
            device.setStatus(DeviceStatus.valueOf(status));
        }
        device.setUpdatedAt(LocalDateTime.now());
        return deviceRepository.save(device);
    }

    public void deleteDevice(Long id) {
        if (!deviceRepository.existsById(id)) {
            throw new DeviceNotFoundException();
        }
        deviceRepository.deleteById(id);
    }
}
