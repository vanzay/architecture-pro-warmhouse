package smarthome.deviceservice.controllers.requests;

import lombok.Data;

@Data
public class UpdateDeviceRequest {
    private String name;
    private String type;
    private String location;
    private String status;
}
