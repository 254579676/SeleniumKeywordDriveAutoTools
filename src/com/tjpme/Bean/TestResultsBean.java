package com.tjpme.Bean;

import java.util.List;

public class TestResultsBean {
	/**
	 * 测试用例编号
	 */
	private String TestSuiteId;
	
	/**
	 * 测试用例描述
	 */
	private String Description;
	/**
	 * 预期结果
	 */
	private String Expectedresult;
	/**
	 * 实际结果
	 */
	private String Actualresult;
	/**
	 * 执行时间
	 */
	private String Excutetime;
	
	private List<TestStepResultsBean> Tsd;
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
	public String getExpectedresult() {
		return Expectedresult;
	}
	public void setExpectedresult(String expectedresult) {
		Expectedresult = expectedresult;
	}
	public String getActualresult() {
		return Actualresult;
	}
	public void setActualresult(String actualresult) {
		Actualresult = actualresult;
	}
	public List<TestStepResultsBean> getTsd() {
		return Tsd;
	}
	public void setTsd(List<TestStepResultsBean> tsd) {
		Tsd = tsd;
	}
	public String getExcutetime() {
		return Excutetime;
	}
	public void setExcutetime(String excutetime) {
		Excutetime = excutetime;
	}
}
