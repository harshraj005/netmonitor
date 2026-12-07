package com.minor.netmonitor.dto;

import java.time.LocalDateTime;

import com.minor.netmonitor.entity.CheckType;
import com.minor.netmonitor.entity.HostStatus;

public class HostResponse {

	private Long id;
	private String name;
	private String address;
	private CheckType checkType;
	private Integer port;
	private Integer checkIntervalSeconds;
	private Boolean enabled;
	private HostStatus status;

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the address
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * @param address the address to set
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return the checkType
	 */
	public CheckType getCheckType() {
		return checkType;
	}

	/**
	 * @param checkType the checkType to set
	 */
	public void setCheckType(CheckType checkType) {
		this.checkType = checkType;
	}

	/**
	 * @return the port
	 */
	public Integer getPort() {
		return port;
	}

	/**
	 * @param port the port to set
	 */
	public void setPort(Integer port) {
		this.port = port;
	}

	/**
	 * @return the checkIntervalSeconds
	 */
	public Integer getCheckIntervalSeconds() {
		return checkIntervalSeconds;
	}

	/**
	 * @param checkIntervalSeconds the checkIntervalSeconds to set
	 */
	public void setCheckIntervalSeconds(Integer checkIntervalSeconds) {
		this.checkIntervalSeconds = checkIntervalSeconds;
	}

	/**
	 * @return the enabled
	 */
	public Boolean getEnabled() {
		return enabled;
	}

	/**
	 * @param enabled the enabled to set
	 */
	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}

	/**
	 * @return the status
	 */
	public HostStatus getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(HostStatus status) {
		this.status = status;
	}

	/**
	 * @return the createdAt
	 */
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param createdAt the createdAt to set
	 */
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	private LocalDateTime createdAt;

	public HostResponse() {
	}

}
