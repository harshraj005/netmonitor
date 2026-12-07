package com.minor.netmonitor.service;

import java.util.List;

import org.hibernate.mapping.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.minor.netmonitor.dto.HostRequest;
import com.minor.netmonitor.dto.HostResponse;
import com.minor.netmonitor.entity.CheckType;
import com.minor.netmonitor.entity.Host;
import com.minor.netmonitor.exception.DuplicateResourceException;
import com.minor.netmonitor.exception.InvalidRequestException;
import com.minor.netmonitor.exception.ResourceNotFoundException;
import com.minor.netmonitor.mapper.HostMapper;
import com.minor.netmonitor.repository.HostRepository;

@Service
@Transactional
public class HostService {

	private final HostRepository repository;
	private final HostMapper mapper;

	// Creating constructor for dependencies Injection
	public HostService(HostRepository repository, HostMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;

	}

	// Creating method 'create' for creating HostResponse
	public HostResponse create(HostRequest request) {

		validateRules(request);

		if (repository.existsByAddress(request.getAddress())) {
			throw new DuplicateResourceException("Address Already Exists");
		}

		Host host = new Host();
		mapper.applyRequest(host, request);
		Host saved = repository.save(host);

		return mapper.toResponse(saved);

	}

	// method getAll for getting all in form of list.
	@Transactional(readOnly = true)
	public List<HostResponse> getAll() {
		return repository.findAll().stream().map(mapper::toResponse).toList();

	}

	// method getbyId
	@Transactional(readOnly = true)
	public HostResponse getById(Long id) {
		Host host = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Host not found with id " + id));
		return mapper.toResponse(host);
	}

	// method update
	public HostResponse update(Long id, HostRequest request) {

		Host host = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Host not found with id " + id));
		validateRules(request);

		boolean addressChanged = !host.getAddress().equals(request.getAddress());
		if (addressChanged && repository.existsByAddress(request.getAddress())) {
			throw new DuplicateResourceException("Address Exists Already" + request.getAddress());
		}

		mapper.applyRequest(host, request);
		Host saved = repository.save(host);
		return mapper.toResponse(saved);

	}

	// method delete
	public void delete(Long id) {
		if (!repository.existsById(id)) {
			throw new ResourceNotFoundException("Host not found with id " + id);
		}
		repository.deleteById(id);
	}

	// Helper method for validating Rules
	private void validateRules(HostRequest request) {
		if (request.getCheckType() == CheckType.TCP_PORT && request.getPort() == null) {
			throw new InvalidRequestException("Port is required for TCP_PORT checks");
		}
	}
}

