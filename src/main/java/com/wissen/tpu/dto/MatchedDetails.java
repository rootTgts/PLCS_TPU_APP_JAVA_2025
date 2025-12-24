package com.wissen.tpu.dto;

public class MatchedDetails {

	private String pensionerId;
	private String panNo;
	private String pensionerName;
	private String dgStatus;
	private String photoMatchStatus;
	private Double photoMatchScore; // Assuming it's a decimal value
	private String status;
	private String inputPhoto;
	private String departmentPhoto;

	public MatchedDetails() {

	}

	public String getPensionerId() {
		return pensionerId;
	}

	public String getInputPhoto() {
		return inputPhoto;
	}

	public void setInputPhoto(String inputPhoto) {
		this.inputPhoto = inputPhoto;
	}

	public String getDepartmentPhoto() {
		return departmentPhoto;
	}

	public void setDepartmentPhoto(String departmentPhoto) {
		this.departmentPhoto = departmentPhoto;
	}

	public void setPensionerId(String pensionerId) {
		this.pensionerId = pensionerId;
	}

	public String getPanNo() {
		return panNo;
	}

	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}

	public String getPensionerName() {
		return pensionerName;
	}

	public void setPensionerName(String pensionerName) {
		this.pensionerName = pensionerName;
	}

	public String getDgStatus() {
		return dgStatus;
	}

	public void setDgStatus(String dgStatus) {
		this.dgStatus = dgStatus;
	}

	public String getPhotoMatchStatus() {
		return photoMatchStatus;
	}

	public void setPhotoMatchStatus(String photoMatchStatus) {
		this.photoMatchStatus = photoMatchStatus;
	}

	public Double getPhotoMatchScore() {
		return photoMatchScore;
	}

	public void setPhotoMatchScore(Double photoMatchScore) {
		this.photoMatchScore = photoMatchScore;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public MatchedDetails(String pensionerId, String panNo, String pensionerName, String dgStatus,
			String photoMatchStatus, Double photoMatchScore, String status) {
		super();
		this.pensionerId = pensionerId;
		this.panNo = panNo;
		this.pensionerName = pensionerName;
		this.dgStatus = dgStatus;
		this.photoMatchStatus = photoMatchStatus;
		this.photoMatchScore = photoMatchScore;
		this.status = status;
	}

	@Override
	public String toString() {
		return "MatchedDetails [pensionerId=" + pensionerId + ", panNo=" + panNo + ", pensionerName=" + pensionerName
				+ ", dgStatus=" + dgStatus + ", photoMatchStatus=" + photoMatchStatus + ", photoMatchScore="
				+ photoMatchScore + ", status=" + status + "]";
	}

	public MatchedDetails(String pensionerId, String panNo, String pensionerName, String dgStatus,
			String photoMatchStatus, Double photoMatchScore, String status, String inputPhoto) {
		super();
		this.pensionerId = pensionerId;
		this.panNo = panNo;
		this.pensionerName = pensionerName;
		this.dgStatus = dgStatus;
		this.photoMatchStatus = photoMatchStatus;
		this.photoMatchScore = photoMatchScore;
		this.status = status;
		this.inputPhoto = inputPhoto;

	}

}
