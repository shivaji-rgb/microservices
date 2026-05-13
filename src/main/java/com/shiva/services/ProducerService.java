package com.shiva.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.shiva.entity.BufMilk;

@Service
public class ProducerService {

	@Autowired
	private KafkaTemplate<String , BufMilk> kafkaTemplate;
	
	public String sendMessage(BufMilk milk) {
		kafkaTemplate.send("shivatpoic","getmilkKey", milk);
		return "milk object has sent";
	}
}
