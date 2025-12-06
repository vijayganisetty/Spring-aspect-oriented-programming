package com.practice.spring.aop.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ShipmentTrackingImpl implements ShipmentTracking{

    @Override
    public String shipmentProcessing() {
        try{
            log.info("Shipment is processing");
            Thread.sleep(1000);
        }
        catch (RuntimeException | InterruptedException exception){
            log.error(exception.getMessage());
        }
        return "shipment processing completed";
    }

    @Override
    public String shipmentTracking() {
        try{
            log.info("Tracking is processing");
            Thread.sleep(1000);
        }
        catch (RuntimeException | InterruptedException exception){
            log.error(exception.getMessage());
        }
            return "Tracking completed";
    }
}
