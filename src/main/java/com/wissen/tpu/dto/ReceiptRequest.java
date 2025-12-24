package com.wissen.tpu.dto;

import javax.validation.constraints.NotBlank;

public class ReceiptRequest {
	@NotBlank(message = "The requestId Is Required.")
	private String requestId;
	@NotBlank(message = "The Department Code Is Required.")
	private String deptcode;
	@NotBlank(message = "The Pensioner Id Is Required.")
	private String pensionerId;

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getDeptcode() {
		return deptcode;
	}

	public void setDeptcode(String deptcode) {
		this.deptcode = deptcode;
	}

	public String getPensionerId() {
		return pensionerId;
	}

	public void setPensionerId(String pensionerId) {
		this.pensionerId = pensionerId;
	}

}
