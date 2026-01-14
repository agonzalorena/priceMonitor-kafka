package com.priceMonitorProducer.service;

import com.priceMonitorProducer.presentation.dto.BinancePriceResponseDTO;
import com.priceMonitorProducer.presentation.dto.PriceDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BinanceService {
    private final RestTemplate restTemplate;

    public BinanceService (RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public PriceDTO getLastPrice(String symbol) {
        String url = "https://api.binance.com/api/v3/ticker/price?symbol=" + symbol;
        try {
            BinancePriceResponseDTO response =
                    restTemplate.getForObject(url, BinancePriceResponseDTO.class);
            if(response == null) {
                return null;
            }
            return new PriceDTO(
                    response.symbol(),
                    response.price(),
                    System.currentTimeMillis()
            );

        }catch (Exception e){
            System.err.println("Error al obtener de Binance: " + e.getMessage());
            return null;
        }
    }
}
