package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.service.TransportService;

@RestController
public class TransportController {
	@Autowired
	private TransportService service;
	
	@PostMapping("/add")
	public ResponseEntity<String> addtransport(@RequestBody Transport transport)
	{
		String output= service.addTransport(transport);
		return ResponseEntity.status(201).body(output);// 201 - created
	}
	@DeleteMapping("/delete")
	public ResponseEntity<String> deletetransport(@RequestParam int id)
	{
		String output= service.deletetransport(id);
		return ResponseEntity.status(200).body(output);
	}

}
