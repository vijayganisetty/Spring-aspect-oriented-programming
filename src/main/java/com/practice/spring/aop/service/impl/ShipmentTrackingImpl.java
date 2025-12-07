package com.practice.spring.aop.service.impl;

import com.practice.spring.aop.annotation.MyAnnotation;
import com.practice.spring.aop.service.ShipmentTracking;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class ShipmentTrackingImpl implements ShipmentTracking{

    @Override
    @MyAnnotation
    public String shipmentProcessing(int id) {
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
    @Transactional
    public String shipmentTracking() {
        try{
            log.info("Tracking is processing");
            Thread.sleep(1000);
            throw new RuntimeException("exception while tracking ");
        }
        catch (InterruptedException exception){
            log.error(exception.getMessage());
        }
            return "Tracking completed";
    }
}
