package com.minor.netmonitor.services;

import org.springframework.stereotype.Service;

import com.minor.netmonitor.dto.HostRequest;
import com.minor.netmonitor.dto.HostResponse;
import com.minor.netmonitor.entity.Host;
import com.minor.netmonitor.exception.DuplicateResourceException;
import com.minor.netmonitor.mapper.HostMapper;
import com.minor.netmonitor.repository.HostRepository;

@Service
public class HostService {

	private static final Exception DuplicateResourceException = null;
	private final HostRepository hostrepository;
	private final HostMapper hostmapper;

	public HostService(HostRepository hr, HostMapper hm) {
		this.hostrepository = hr;
		this.hostmapper = hm;

	}

	public HostResponse create(HostRequest request) throws Exception {
		
		if(hostrepository.existsByAddress(request.getAddress())) {
			throw DuplicateResourceException;
		}
			
		return null;

	}
}
