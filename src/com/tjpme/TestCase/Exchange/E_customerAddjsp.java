package com.tjpme.TestCase.Exchange;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import com.tjpme.util.ILog;
import com.tjpme.util.PageObjectUtils;

public class E_customerAddjsp {
	

	/**
	 * 所属会员下拉列表
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_memberNo (String findelementBy,String expression,String data){
		PageObjectUtils.selectValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	
	/**
	 * 所属机构下拉列表
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_organization (String findelementBy,String expression,String data){
		PageObjectUtils.selectValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 交易账号
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_shortId (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 客户名称
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_customerName (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * FATCA客户分类下拉列表
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_usaPeople (String findelementBy,String expression,String data){
		PageObjectUtils.selectValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 证件类型下拉列表
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_papersType (String findelementBy,String expression,String data){
		PageObjectUtils.selectValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 证件号码
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_papersName (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 联系电话
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_phone (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 传真机号
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_fax (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 邮政编码
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_postCode (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 电子邮箱
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_email (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 通讯地址
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_address (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 省份下拉列表
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_province1 (String findelementBy,String expression,String data){
		PageObjectUtils.selectValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 城市下拉列表
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_city1 (String findelementBy,String expression,String data){
		PageObjectUtils.selectValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 区/县
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_area (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 交易密码
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_password (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 交易密码确认
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_password1 (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 电话密码
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_phonePassword (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 电话密码确认
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Input_phonePassword1 (String findelementBy,String expression,String data){
		PageObjectUtils.setInputValue(E_OpBrowser.driver, findelementBy, expression, data);
	}
	/**
	 * 添加
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void Add_button_Click (String findelementBy,String expression,String data){
		ILog.log("点击【添加】按钮");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		PageObjectUtils.clickButtonLink(E_OpBrowser.driver, findelementBy, expression, data);
	}

	
	/**
	 * 检查点
	 * @param findelementBy
	 * @param expression
	 * @param data
	 * @throws InterruptedException 
	 */
	public static int Check_Point (String data) throws InterruptedException{
		//1：失败  0：成功
		int result=1; 
		 if(isAlertPresent()){
			 Alert javascriptAlert = E_OpBrowser.driver.switchTo().alert();
			 ILog.log("弹框信息提示："+javascriptAlert.getText());
			 javascriptAlert.accept();
			 Thread.sleep(2000);
			 if(isAlertPresent()){
				 Alert javascriptAlert1 = E_OpBrowser.driver.switchTo().alert();
				 String res=javascriptAlert1.getText();
				 ILog.log("弹框信息确认："+res);
				 javascriptAlert.accept();
				 if(res.equals("操作成功")){
					 ILog.log("【预期结果】："+data + "=====>【实际结果】:成功");
					 result=0;
				 }else{
					 ILog.log("【预期结果】："+data + "=====>【实际结果】:失败");
				 }
			 }
			 E_OpBrowser.driver.switchTo().defaultContent();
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
}
