package smarthome.deviceservice.events;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;
import smarthome.deviceservice.events.messages.DeviceStatusCommand;

@Slf4j
@Service
public class MessageListener {

    @KafkaListener(topics = "${telemetry.command.topic}", containerFactory = "kafkaListenerContainerFactory", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(Message<DeviceStatusCommand> command) {
        log.info("Received device status command {}", command.getPayload());
    }
}
