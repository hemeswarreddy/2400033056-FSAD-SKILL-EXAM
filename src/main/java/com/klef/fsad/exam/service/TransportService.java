package com.klef.fsad.exam.service;

import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Transport;

@Service
public interface TransportService {
	public String addTransport(Transport transport);
	public String deleteTransport(int id);
}
