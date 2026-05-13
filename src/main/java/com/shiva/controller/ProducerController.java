package com.shiva.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shiva.entity.BufMilk;
import com.shiva.services.ProducerService;

@RestController
@RequestMapping("kafka")
public class ProducerController {
	@Autowired
	private ProducerService service;

	@PostMapping("/addmilk")
	public ResponseEntity<String> addMilk(@RequestBody BufMilk milk){
		
		String msg = service.sendMessage(milk);
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
}
