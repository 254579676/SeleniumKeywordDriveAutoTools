package com.tjpme.Bean;

public class TestSuiteBean {

	
	private String TestSuiteId;
	private String Description;
	private String ExcuResult;
	private String OperClient;
	public String getOperClient() {
		return OperClient;
	}
	public void setOperClient(String operClient) {
		OperClient = operClient;
	}
	public String getExcuResult() {
		return ExcuResult;
	}
	public void setExcuResult(String excuResult) {
		ExcuResult = excuResult;
	}
	public String getTestSuiteId() {
		return TestSuiteId;
	}
	public void setTestSuiteId(String testSuiteId) {
		TestSuiteId = testSuiteId;
	}
	public String getDescription() {
		return Description;
	}
	public void setDescription(String description) {
		Description = description;
	}
}
