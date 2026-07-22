package com.tjpme.TestCase.Exchange;

import java.util.Set;

import com.tjpme.util.PageObjectUtils;

public class E_customerMaintenancejsp {
	
	
	/**
	 * 添加客户按钮
	 * @param findelementBy
	 * @param expression
	 * @param data
	 * @throws InterruptedException 
	 */
	public static void AddCustomer_button_Click (String findelementBy,String expression,String data) throws InterruptedException{
		
		//E_OpBrowser.driver.switchTo().frame(E_OpBrowser.driver.findElement(By.name("mainFrame")));
		E_OpBrowser.driver.switchTo().frame("workspace");
		E_OpBrowser.driver.switchTo().frame("mainFrame");
		PageObjectUtils.clickButtonLink(E_OpBrowser.driver, findelementBy, expression, data);
		//E_OpBrowser.driver.switchTo().defaultContent();
		Thread.sleep(500);
		Set<String> allWindowsId =E_OpBrowser.driver.getWindowHandles();
        
        // 获取所有的打开窗口的句柄
        for (String windowId : allWindowsId) {
            if (E_OpBrowser.driver.switchTo().window(windowId).getTitle().contains("客户信息添加")) {
            	E_OpBrowser.driver.switchTo().window(windowId);
                break;
            }
        }
		
	}
	/**
	 * 点击查询
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Query_Click (String findelementBy,String expression,String data){
		E_OpBrowser.driver.switchTo().frame("workspace");
		E_OpBrowser.driver.switchTo().frame("mainFrame");
		PageObjectUtils.clickButtonLink(E_OpBrowser.driver, findelementBy, expression, data);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		E_OpBrowser.driver.switchTo().defaultContent();
	}
	
}
