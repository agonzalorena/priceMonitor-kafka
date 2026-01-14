package com.priceMonitorConsumer.service;

import com.priceMonitorConsumer.presentation.dto.PriceDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class PriceConsumer {
    /*private final SimpMessagingTemplate messagingTemplate;*/
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "price-topic", groupId = "price-monitor-group")
    public void consumePrice(String message){
        try {
            PriceDTO priceDTO = objectMapper.readValue(message, PriceDTO.class);

            System.out.println("DTO convertido: " + priceDTO);


        }catch (Exception e){
            System.err.println("Error al consumir mensaje de Kafka: " + e.getMessage());
        }
    }
}
