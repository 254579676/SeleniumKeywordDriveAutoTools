package com.tjpme.Bean;

public class TestStepBean {

	private String TestSuiteId;
	private String Ts_id;
	private String Description;
	private String PageName = "";
	private String PageObject = "";
	private String Action_Keyword;
	
	public String getPageName() {
		return PageName;
	}
	public void setPageName(String pageName) {
		PageName = pageName;
	}
	public String getTestSuiteId() {
		return TestSuiteId;
	}
	public void setTestSuiteId(String testSuiteId) {
		TestSuiteId = testSuiteId;
	}
	public String getTs_id() {
		return Ts_id;
	}
	public void setTs_id(String ts_id) {
		Ts_id = ts_id;
	}
	public String getDescription() {
		return Description;
	}
	public void setDescription(String description) {
		Description = description;
	}
	public String getPageObject() {
		return PageObject;
	}
	public void setPageObject(String pageObject) {
		PageObject = pageObject;
	}
	public String getAction_Keyword() {
		return Action_Keyword;
	}
	public void setAction_Keyword(String action_Keyword) {
		Action_Keyword = action_Keyword;
	}
	
}
