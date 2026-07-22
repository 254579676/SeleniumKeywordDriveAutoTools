package com.tjpme.ObjectRepository.Exchange;

public class E_ObjectRepository {
	public String PageObject;//页面对象
	public String FindElementBy;//控件查找方式：by.Id,by.Name,by.Xpath
	public String Expression;//控件查找表达式
	
	public String getPageObject() {
		return PageObject;
	}
	public void setPageObject(String pageObject) {
		PageObject = pageObject;
	}
	public String getFindElementBy() {
		return FindElementBy;
	}
	public void setFindElementBy(String findElementBy) {
		FindElementBy = findElementBy;
	}
	public String getExpression() {
		return Expression;
	}
	public void setExpression(String expression) {
		Expression = expression;
	}
}
