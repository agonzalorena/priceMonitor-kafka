package com.priceMonitorProducer.service;

import com.priceMonitorProducer.presentation.dto.PriceDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PriceService {
    private final KafkaTemplate<String, PriceDTO> kafkaTemplate;
    private final BinanceService binanceService;
    private final String TOPIC = "price-topic";


    /*@Scheduled(fixedRate = 5000)
    public void sendCryptoPrice(){
        try {
            PriceDTO price = binanceService.getLastPrice("PEPEUSDT");
            if(price == null) {
                System.err.println("No se obtuvo precio de Binance");
                return;
            }
            kafkaTemplate.send(TOPIC,price);
            System.out.println("Enviado a Kafka: " + price);
        }catch (Exception e){
            System.out.println("Error sending price to Kafka: " + e.getMessage());
        }
    }*/
    @Scheduled(fixedRate = 5000)
    public void sendHyperPrice(){
        //generar un precio entre 1300 y 1700
        String minPrice = "1300";
        String maxPrice = "1700";
        String randomPrice = String.valueOf((int)(Math.random() * (Integer.parseInt(maxPrice) - Integer.parseInt(minPrice))) + Integer.parseInt(minPrice));
        try {
            PriceDTO price = new PriceDTO("HYPERUSDT", randomPrice, System.currentTimeMillis());
            kafkaTemplate.send(TOPIC,price);
            System.out.println("Enviado a Kafka: " + price);
        } catch (Exception e) {
            System.out.println("Error sending Hyper price: " + e.getMessage());
        }
    }
}
