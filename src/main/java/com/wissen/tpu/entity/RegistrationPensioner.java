package com.wissen.tpu.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "registration_pensioner")
public class RegistrationPensioner {

	@Id
	@Column(name = "request_id", nullable = false, unique = true)
	private String requestId;

	@Column(name = "ppo_no", nullable = true)
	private String ppoNo;

	@Column(name = "pensioner_id", nullable = true)
	private String pensionerId;

	@Column(name = "verifier_mobile", nullable = true)
	private String verifierMobile;

	@Column(name = "pensioner_name", nullable = true)
	private String pensionerName;

	@Column(name = "pan_no", nullable = true)
	private String panNo;

	@Column(name = "pensioner_bank_no", nullable = true)
	private String pensionerBankNo;

	@Column(name = "input_photo_UUID", nullable = true)
	private String inputPhotoUUID;

	@Column(name = "aadhaar_number", nullable = true)
	private String aadhaarNumber;

	@Column(name = "photo_match_score", nullable = true)
	private String photoMatchScore;

	@Column(name = "dg_status", nullable = true)
	private String dgStatus;

	@Column(name = "photo_match_status", nullable = true)
	private String photoMatchStatus;

	@Column(name = "status", nullable = true)
	private String status;

	@Column(name = "mobile_no", nullable = true)
	private String mobileNo;

	@Column(name = "dep_code", nullable = true)
	private String depCode;

	@Column(name = "department", nullable = true)
	private String department;

	@Column(name = "stage", nullable = true)
	private String stage;

	@Column(name = "applicationNumber", nullable = true)
	private String applicationNumber;

	@Column(name = "verifier_status")
	private String verifierStatus;

	@Column(name = "approver_status")
	private String approverStatus;
	
	@Column(name = "verifier_remark")
	private String verifierRemark;
	
	@Column(name = "approver_remark")
	private String approverRemark;
	
	@Column(name = "re_marriage")
	private String re_marriage;
	
	@CreationTimestamp
	@Column(name = "created_time", nullable = false, updatable = false)
	private LocalDateTime createdTime;

	@Column(name = "modified_time")
	@UpdateTimestamp
	private LocalDateTime modifiedDate;
	
	

	public String getVerifierRemark() {
		return verifierRemark;
	}

	public void setVerifierRemark(String verifierRemark) {
		this.verifierRemark = verifierRemark;
	}

	public String getApproverRemark() {
		return approverRemark;
	}

	public void setApproverRemark(String approverRemark) {
		this.approverRemark = approverRemark;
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

	public String getPhotoMatchScore() {
		return photoMatchScore;
	}

	public void setPhotoMatchScore(String photoMatchScore) {
		this.photoMatchScore = photoMatchScore;
	}

	@PrePersist
	protected void onCreate() {
		this.createdTime = LocalDateTime.now();
	}

	public String getPanNo() {
		return panNo;
	}

	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}

	public String getVerifierMobile() {
		return verifierMobile;
	}

	public void setVerifierMobile(String verifierMobile) {
		this.verifierMobile = verifierMobile;
	}

	public String getPensionerName() {
		return pensionerName;
	}

	public void setPensionerName(String pensionerName) {
		this.pensionerName = pensionerName;
	}

	public String getApplicationNumber() {
		return applicationNumber;
	}

	public void setApplicationNumber(String applicationNumber) {
		this.applicationNumber = applicationNumber;
	}

	// Getters and Setters
	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getPpoNo() {
		return ppoNo;
	}

	public void setPpoNo(String ppoNo) {
		this.ppoNo = ppoNo;
	}

	public String getPensionerId() {
		return pensionerId;
	}

	public void setPensionerId(String pensionerId) {
		this.pensionerId = pensionerId;
	}

	public String getPensionerBankNo() {
		return pensionerBankNo;
	}

	public void setPensionerBankNo(String pensionerBankNo) {
		this.pensionerBankNo = pensionerBankNo;
	}

	public String getDgStatus() {
		return dgStatus;
	}

	public void setDgStatus(String dgStatus) {
		this.dgStatus = dgStatus;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public LocalDateTime getCreatedTime() {
		return createdTime;
	}

	public String getInputPhotoUUID() {
		return inputPhotoUUID;
	}

	public void setInputPhotoUUID(String inputPhotoUUID) {
		this.inputPhotoUUID = inputPhotoUUID;
	}

	public String getAadhaarNumber() {
		return aadhaarNumber;
	}

	public void setAadhaarNumber(String aadhaarNumber) {
		this.aadhaarNumber = aadhaarNumber;
	}

	public String getPhotoMatchStatus() {
		return photoMatchStatus;
	}

	public void setPhotoMatchStatus(String photoMatchStatus) {
		this.photoMatchStatus = photoMatchStatus;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDepCode() {
		return depCode;
	}

	public void setDepCode(String depCode) {
		this.depCode = depCode;
	}

	public LocalDateTime getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(LocalDateTime modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public void setCreatedTime(LocalDateTime createdTime) {
		this.createdTime = createdTime;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}
	
	
	public String getRe_marriage() {
		return re_marriage;
	}

	public void setRe_marriage(String re_marriage) {
		this.re_marriage = re_marriage;
	}

	@Override
	public String toString() {
		return "RegistrationPensioner [requestId=" + requestId + ", ppoNo=" + ppoNo + ", pensionerId=" + pensionerId
				+ ", verifierMobile=" + verifierMobile + ", pensionerName=" + pensionerName + ", panNo=" + panNo
				+ ", pensionerBankNo=" + pensionerBankNo + ", inputPhotoUUID=" + inputPhotoUUID + ", aadhaarNumber="
				+ aadhaarNumber + ", photoMatchScore=" + photoMatchScore + ", dgStatus=" + dgStatus
				+ ", photoMatchStatus=" + photoMatchStatus + ", status=" + status + ", mobileNo=" + mobileNo
				+ ", depCode=" + depCode + ", department=" + department + ", stage=" + stage + ", re_marriage=" + re_marriage + ", applicationNumber="
				+ applicationNumber + ", verifierStatus=" + verifierStatus + ", approverStatus=" + approverStatus
				+ ", createdTime=" + createdTime + ", modifiedDate=" + modifiedDate + ", getVerifierStatus()="
				+ getVerifierStatus() + ", getApproverStatus()=" + getApproverStatus() + ", getPhotoMatchScore()="
				+ getPhotoMatchScore() + ", getPanNo()=" + getPanNo() + ", getVerifierMobile()=" + getVerifierMobile()
				+ ", getPensionerName()=" + getPensionerName() + ", getApplicationNumber()=" + getApplicationNumber()
				+ ", getRequestId()=" + getRequestId() + ", getPpoNo()=" + getPpoNo() + ", getPensionerId()="
				+ getPensionerId() + ", getPensionerBankNo()=" + getPensionerBankNo() + ", getDgStatus()="
				+ getDgStatus() + ", getMobileNo()=" + getMobileNo() + ", getCreatedTime()=" + getCreatedTime()
				+ ", getInputPhotoUUID()=" + getInputPhotoUUID() + ", getAadhaarNumber()=" + getAadhaarNumber()
				+ ", getPhotoMatchStatus()=" + getPhotoMatchStatus() + ", getStatus()=" + getStatus()
				+ ", getDepCode()=" + getDepCode() + ", getModifiedDate()=" + getModifiedDate() + ", getDepartment()="
				+ getDepartment() + ", getStage()=" + getStage() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}