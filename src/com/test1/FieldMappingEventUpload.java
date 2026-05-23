package com.test1;

public class FieldMappingEventUpload {
	private Integer fieldMappingEventImportId;
	private String dsName;
	private String fileName;
	private String fieldMappingEventImportedBy;
	private String remarks;
	private String nextAction;
	private boolean approvalRequired;
	private String autoAppproval;
	private String creatioDate;
	private String modifiedDate;
	private String entityState;

	public FieldMappingEventUpload() {

	}

	public FieldMappingEventUpload(Integer fieldMappingEventImportId, String dsName, String fileName,
			String fieldMappingEventImportedBy, String remarks, String nextAction, boolean approvalRequired,
			String autoAppproval, String creatioDate, String modifiedDate, String entityState) {
		super();
		this.fieldMappingEventImportId = fieldMappingEventImportId;
		this.dsName = dsName;
		this.fileName = fileName;
		this.fieldMappingEventImportedBy = fieldMappingEventImportedBy;
		this.remarks = remarks;
		this.nextAction = nextAction;
		this.approvalRequired = approvalRequired;
		this.autoAppproval = autoAppproval;
		this.creatioDate = creatioDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public Integer getFieldMappingEventImportId() {
		return fieldMappingEventImportId;
	}

	public void setFieldMappingEventImportId(Integer fieldMappingEventImportId) {
		this.fieldMappingEventImportId = fieldMappingEventImportId;
	}

	public String getDsName() {
		return dsName;
	}

	public void setDsName(String dsName) {
		this.dsName = dsName;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFieldMappingEventImportedBy() {
		return fieldMappingEventImportedBy;
	}

	public void setFieldMappingEventImportedBy(String fieldMappingEventImportedBy) {
		this.fieldMappingEventImportedBy = fieldMappingEventImportedBy;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getNextAction() {
		return nextAction;
	}

	public void setNextAction(String nextAction) {
		this.nextAction = nextAction;
	}

	public boolean isApprovalRequired() {
		return approvalRequired;
	}

	public void setApprovalRequired(boolean approvalRequired) {
		this.approvalRequired = approvalRequired;
	}

	public String getAutoAppproval() {
		return autoAppproval;
	}

	public void setAutoAppproval(String autoAppproval) {
		this.autoAppproval = autoAppproval;
	}

	public String getCreatioDate() {
		return creatioDate;
	}

	public void setCreatioDate(String creatioDate) {
		this.creatioDate = creatioDate;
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
