package com.test1;

public class MetaAssessment {
	private long assessmentFormatAccountCode;
	private String assessmentFormatAccountName;
	private String assessmentFormatAccountDesc;
	private String remarks;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public MetaAssessment() {

	}

	public MetaAssessment(long assessmentFormatAccountCode, String assessmentFormatAccountName,
			String assessmentFormatAccountDesc, String remarks, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.assessmentFormatAccountCode = assessmentFormatAccountCode;
		this.assessmentFormatAccountName = assessmentFormatAccountName;
		this.assessmentFormatAccountDesc = assessmentFormatAccountDesc;
		this.remarks = remarks;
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

	public String getAssessmentFormatAccountName() {
		return assessmentFormatAccountName;
	}

	public void setAssessmentFormatAccountName(String assessmentFormatAccountName) {
		this.assessmentFormatAccountName = assessmentFormatAccountName;
	}

	public String getAssessmentFormatAccountDesc() {
		return assessmentFormatAccountDesc;
	}

	public void setAssessmentFormatAccountDesc(String assessmentFormatAccountDesc) {
		this.assessmentFormatAccountDesc = assessmentFormatAccountDesc;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
