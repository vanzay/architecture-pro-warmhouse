package smarthome.deviceservice.controllers.requests;

import lombok.Data;

@Data
public class AddDeviceRequest {
    private String serialNumber;
    private String name;
    private String type;
    private String location;
    private String status;
}
