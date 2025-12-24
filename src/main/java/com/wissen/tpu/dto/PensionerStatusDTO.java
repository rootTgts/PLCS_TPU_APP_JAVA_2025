package com.wissen.tpu.dto;

public class PensionerStatusDTO {
	private String pensionerId;
	private String status;
	private String verifierStatus;
	private String approverStatus;
	private String submittedTime;
	private String approvedTime;

	public String getPensionerId() {
		return pensionerId;
	}

	public void setPensionerId(String pensionerId) {
		this.pensionerId = pensionerId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getVerifierStatus() {
		return verifierStatus;
	}

	public void setVerifierStatus(String verifierStatus) {
		this.verifierStatus = verifierStatus;
	}

	public String getApproverStatus() {
		return approverStatus;
	}

	public void setApproverStatus(String approverStatus) {
		this.approverStatus = approverStatus;
	}

	public String getSubmittedTime() {
		return submittedTime;
	}

	public void setSubmittedTime(String submittedTime) {
		this.submittedTime = submittedTime;
	}

	public String getApprovedTime() {
		return approvedTime;
	}

	public void setApprovedTime(String approvedTime) {
		this.approvedTime = approvedTime;
	}

	@Override
	public String toString() {
		return "PensionerStatusDTO [pensionerId=" + pensionerId + ", status=" + status + ", verifierStatus="
				+ verifierStatus + ", approverStatus=" + approverStatus + ", submittedTime=" + submittedTime
				+ ", approvedTime=" + approvedTime + "]";
	}

}
