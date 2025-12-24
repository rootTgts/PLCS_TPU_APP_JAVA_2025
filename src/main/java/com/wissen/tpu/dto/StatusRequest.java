package com.wissen.tpu.dto;

import javax.validation.constraints.NotBlank;

public class StatusRequest {
	@NotBlank(message = "The requestId is required.")
	private String requestId;
	@NotBlank(message = "The Departmet Code is required.")
	private String deptcode;
	private String type;
	private String number;

	public String getDeptcode() {
		return deptcode;
	}

	public void setDeptcode(String deptcode) {
		this.deptcode = deptcode;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

}
