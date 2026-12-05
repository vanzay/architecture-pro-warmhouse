package smarthome.deviceservice.events.messages;

import lombok.Data;

@Data
public class DeviceStatusEvent {
    private long deviceId;
    private String status;
    private double value;
}
