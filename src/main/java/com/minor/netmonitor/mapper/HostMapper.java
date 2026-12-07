package com.minor.netmonitor.mapper;

import org.springframework.stereotype.Component;

import com.minor.netmonitor.dto.*;
import com.minor.netmonitor.entity.Host;

@Component
public class HostMapper {

	public HostResponse toResponse(Host host) {

		HostResponse hostres = new HostResponse();

		hostres.setAddress(host.getAddress());
		hostres.setCheckIntervalSeconds(host.getCheckIntervalSeconds());
		hostres.setCheckType(host.getCheckType());
		hostres.setCreatedAt(host.getCreatedAt());
		hostres.setEnabled(host.getEnabled());
		hostres.setId(host.getId());
		hostres.setName(host.getName());
		hostres.setPort(host.getPort());
		hostres.setStatus(host.getStatus());
		return hostres;

	}

	public void applyRequest(Host host, HostRequest hostreq) {
		host.setAddress(hostreq.getAddress());
		host.setCheckType(hostreq.getCheckType());
		host.setCheckIntervalSeconds(hostreq.getCheckIntervalSeconds());
		host.setName(hostreq.getName());
		host.setPort(hostreq.getPort());

		if (hostreq.getEnabled() != null)
			host.setEnabled(hostreq.getEnabled());

	}
}
