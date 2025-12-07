package com.practice.spring.aop;

import com.practice.spring.aop.service.ShipmentTracking;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;

@SpringBootTest
@Slf4j
class AopApplicationTests {

	@Autowired
	private ShipmentTracking shipmentTracking;

	@Test
	public void shipmentProcessing()  {
		log.info(shipmentTracking.shipmentProcessing(10));
	}

	@Test
	public void shipmentTrackingTest(){
		log.info(shipmentTracking.shipmentTracking());
	}
}
