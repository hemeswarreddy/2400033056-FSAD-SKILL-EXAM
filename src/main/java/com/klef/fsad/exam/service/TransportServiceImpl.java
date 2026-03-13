package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

public class TransportServiceImpl implements TransportService {

	
	private TransportRepository repository;
	@Override
	public String addTransport(Transport transport) {
		repository.save(transport);
		return "transport Added Successfully";
	}

	@Override
	public String deleteTransport(int id) {
		repository.findById(id);
		repository.deleteById(id);
		return "transport deleted successfully";
	}
	
	

}
