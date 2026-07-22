package com.tjpme.TestCase.Exchange;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import com.tjpme.util.ILog;
import com.tjpme.util.PageObjectUtils;

public class E_logonjsp {
	
	
	/**
	 * 输入用户名
	 * @param OR
	 */
	public static void Input_Name (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	
	/**
	 * 输入密码
	 * 
	 * @param OR
	 */
	public static void Input_Password (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 输入验证码
	 * 
	 * @param OR
	 */
	public static void Input_Runnum (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	
	/**
	 * 点击登录按钮
	 * @param OR
	 */
	public static void Login_Click (String findelementBy,String expression,String data){
		
		PageObjectUtils.clickButtonLink(E_OpBrowser.driver, findelementBy, expression, data);
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static int Check_Point (String data){
		//1：失败  0：成功
		int result=1; 
		 if(isAlertPresent()){
			 Alert javascriptAlert = E_OpBrowser.driver.switchTo().alert();
			 ILog.log("弹框信息："+javascriptAlert.getText());
			 javascriptAlert.accept();
			 ILog.log("【预期结果】："+data + "=====>【实际结果】:登录失败");
		 }
		 else{
			 ILog.log("【预期结果】："+data + "=====>【实际结果】:登录成功");
			 result=0;
		 } 
		 return result;
	}

	private static boolean isAlertPresent() {
		try {
			E_OpBrowser.driver.switchTo().alert();
			return true;
		} catch (NoAlertPresentException e) {
			return false;
		}
	}
	/**
	 * 点击登出按钮
	 * @param OR
	 */
	public static void Logout_Click (String findelementBy,String expression,String data){
		PageObjectUtils.clickButtonLink(E_OpBrowser.driver, findelementBy, expression, data);
		
	}
}
