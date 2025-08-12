package com.test1;

public class MetaAssessmentMechanisms {
	private long assessmentFormatAccountCode;
	private String imageProctoring;
	private String videoProctoring;
	private String cheatingPreventionTechs;
	private String verifyToken;
	private String onTimeUpdates;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public MetaAssessmentMechanisms() {

	}

	public MetaAssessmentMechanisms(long assessmentFormatAccountCode, String imageProctoring, String videoProctoring,
			String cheatingPreventionTechs, String verifyToken, String onTimeUpdates, String creationDate,
			String modifiedDate, String entityState) {
		super();
		this.assessmentFormatAccountCode = assessmentFormatAccountCode;
		this.imageProctoring = imageProctoring;
		this.videoProctoring = videoProctoring;
		this.cheatingPreventionTechs = cheatingPreventionTechs;
		this.verifyToken = verifyToken;
		this.onTimeUpdates = onTimeUpdates;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getAssessmentFormatAccountCode() {
		return assessmentFormatAccountCode;
	}

	public void setAssessmentFormatAccountCode(long assessmentFormatAccountCode) {
		this.assessmentFormatAccountCode = assessmentFormatAccountCode;
	}

	public String getImageProctoring() {
		return imageProctoring;
	}

	public void setImageProctoring(String imageProctoring) {
		this.imageProctoring = imageProctoring;
	}

	public String getVideoProctoring() {
		return videoProctoring;
	}

	public void setVideoProctoring(String videoProctoring) {
		this.videoProctoring = videoProctoring;
	}

	public String getCheatingPreventionTechs() {
		return cheatingPreventionTechs;
	}

	public void setCheatingPreventionTechs(String cheatingPreventionTechs) {
		this.cheatingPreventionTechs = cheatingPreventionTechs;
	}

	public String getVerifyToken() {
		return verifyToken;
	}

	public void setVerifyToken(String verifyToken) {
		this.verifyToken = verifyToken;
	}

	public String getOnTimeUpdates() {
		return onTimeUpdates;
	}

	public void setOnTimeUpdates(String onTimeUpdates) {
		this.onTimeUpdates = onTimeUpdates;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
