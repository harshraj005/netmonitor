package com.minor.netmonitor.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;

@Entity
public class Host {
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String address;
	@Enumerated (EnumType.STRING)
	private CheckType checkType;
	private Integer port;
	private Integer checkIntervalSeconds = 30;
	private Boolean enabled = true;
	@Enumerated (EnumType.STRING)
	private HostStatus status = HostStatus.UNKNOWN;
	private LocalDateTime createdAt;
	
	@PrePersist
	void onCreate() {
		createdAt = LocalDateTime.now();
	}
	
	//Constructor defined
	public Host() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public CheckType getCheckType() {
		return checkType;
	}

	public void setCheckType(CheckType checkType) {
		this.checkType = checkType;
	}

	public Integer getPort() {
		return port;
	}

	public void setPort(Integer port) {
		this.port = port;
	}

	public Integer getCheckIntervalSeconds() {
		return checkIntervalSeconds;
	}

	public void setCheckIntervalSeconds(Integer checkIntervalSeconds) {
		this.checkIntervalSeconds = checkIntervalSeconds;
	}

	public Boolean getEnabled() {
		return enabled;
	}

	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}

	public HostStatus getStatus() {
		return status;
	}

	public void setStatus(HostStatus status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
}
