package com.minor.netmonitor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.minor.netmonitor.entity.Host;

public interface HostRepository  extends JpaRepository<Host, Long>{
	
	List<Host> findByEnabledTrue();
	
	boolean existsByAddress(String address);
}
