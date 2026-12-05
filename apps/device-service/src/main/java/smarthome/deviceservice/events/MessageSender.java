package smarthome.deviceservice.events;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import smarthome.deviceservice.events.messages.DeviceStatusEvent;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageSender {

    private final KafkaTemplate<String, DeviceStatusEvent> kafkaTemplate;
    @Value("${telemetry.event.topic}")
    private String telemetryTopic;

    public void sendDeviceTelemetry(DeviceStatusEvent event) {
        var producerRecord = new ProducerRecord<String, DeviceStatusEvent>(telemetryTopic, event);
        var completableFuture = kafkaTemplate.send(producerRecord);
        log.info("Sending kafka message on topic {}", telemetryTopic);

        completableFuture.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("Kafka message successfully sent on topic {} and value {}", telemetryTopic, result.getProducerRecord().value());
            } else {
                log.error("An error occurred while sending kafka message for event with value {}", producerRecord);
            }
        });
    }
}