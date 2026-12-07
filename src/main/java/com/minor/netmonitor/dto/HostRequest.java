package com.minor.netmonitor.dto;

import com.minor.netmonitor.entity.CheckType;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class HostRequest {

	@NotBlank(message = "Name is required")
	@Size(max = 100)
	private String name;
	@NotBlank(message = "Address is required")
	@Size(max = 255)
	private String address;
	@NotNull
	private CheckType checkType;
	@Min(1)
	@Max(65535)
	private Integer port;
	@NotNull
	@Min(5)
	private Integer checkIntervalSeconds;
	// NoRule
	private Boolean enabled;

	public HostRequest() {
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

}
