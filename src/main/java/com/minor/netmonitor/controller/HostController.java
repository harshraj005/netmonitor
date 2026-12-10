package com.minor.netmonitor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.minor.netmonitor.dto.HostRequest;
import com.minor.netmonitor.dto.HostResponse;
import com.minor.netmonitor.service.HostService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/hosts")
public class HostController {

	private final HostService service;
	
	public HostController(HostService service) {
		this.service = service;
	}
	
	//CREATE -> POST /api/hosts
	@PostMapping
	public ResponseEntity<HostResponse> create(@RequestBody @Valid HostRequest request){
		HostResponse created = service.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}
	
	//GET ALL -> GET /api/hosts
	@GetMapping
	public List<HostResponse> getAll(){
		return service.getAll();
	}
	
	//ET ONE -> GET /api/hosts/{id}
	@GetMapping("/{id}")
	public HostResponse getById(@PathVariable Long id) {
		return service.getById(id);
	}
	
	//UPDATE -> PUT /api/hosts/{id}
	@PutMapping("/{id}")
    public HostResponse update(@PathVariable Long id, @Valid @RequestBody HostRequest request) {
        return service.update(id, request);
    }
	
	//DELETE -> DELETE /api/hosts/{id}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete( @PathVariable Long id){
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
