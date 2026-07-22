package com.tjpme.Bean;

public class ActionSelect {

	public String ByType;//控件查找方式by.Id,by.Name,by.Xpath
	public String ByValue;//查找表达式
	public String Item_id;//查找标签
	public String getItem_id() {
		return Item_id;
	}
	public void setItem_id(String item_id) {
		Item_id = item_id;
	}
	public String getByType() {
		return ByType;
	}
	public void setByType(String byType) {
		ByType = byType;
	}
	public String getByValue() {
		return ByValue;
	}
	public void setByValue(String byValue) {
		ByValue = byValue;
	}
}
