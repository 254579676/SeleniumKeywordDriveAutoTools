package com.tjpme.TestCase.Exchange;

import com.tjpme.util.PageObjectUtils;

public class E_leftFramejsp {

	/**
	 * 点击客户管理标签
	 * @param findelementBy
	 * @param expression
	 * @param data
	 * @throws Exception 
	 */
	public static void CustomeManageLink_Click (String findelementBy,String expression,String data) throws Exception{
		E_OpBrowser.driver.switchTo().frame("leftFrame");
		PageObjectUtils.clickButtonLink(E_OpBrowser.driver, findelementBy, expression, data);
		E_OpBrowser.driver.switchTo().defaultContent();
		
	}
	/**
	 * 点击客户维护标签
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void CustomeMaintenanceLink_Click(String findelementBy,String expression,String data){
		E_OpBrowser.driver.switchTo().frame("leftFrame");
		PageObjectUtils.clickButtonLink(E_OpBrowser.driver, findelementBy, expression, data);
		E_OpBrowser.driver.switchTo().defaultContent();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
