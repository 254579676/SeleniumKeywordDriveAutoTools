package com.tjpme.util;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * 页面常见控件的操作方法 1、输入框 2、下拉选择框 3、单选框 4、超链接 5、按钮
 * 
 * @author chengwei
 *
 */
public class PageObjectUtils {
	/**
	 * 页面输入框填写值
	 * 
	 * @param dr
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void setInputValue(WebDriver driver, String findelementBy, String expression, String data) {
		try {

			if (findelementBy.equals("by_name")) {
				driver.findElement(By.name(expression)).clear();
				driver.findElement(By.name(expression)).sendKeys(data);
			}
			if (findelementBy.equals("by_id")) {
				driver.findElement(By.id(expression)).clear();
				driver.findElement(By.id(expression)).sendKeys(data);
			}
			if (findelementBy.equals("by_xpath")) {
				driver.findElement(By.xpath(expression)).clear();
				driver.findElement(By.xpath(expression)).sendKeys(data);
			}
			if (findelementBy.equals("by_classname")) {
				driver.findElement(By.className(expression)).clear();
				driver.findElement(By.className(expression)).sendKeys(data);
			}
			// E_OpBrowser.driver.switchTo().defaultContent();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}

	/**
	 * 下拉列表选择
	 * 
	 * @param dr
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void selectValue(WebDriver driver, String findelementBy, String expression, String data) {
		try {

			if (findelementBy.equals("by_name")) {

				Select item = new Select(driver.findElement(By.name(expression)));
				item.selectByValue(data);
			}
			if (findelementBy.equals("by_id")) {
				Select item = new Select(driver.findElement(By.id(expression)));
				item.selectByValue(data);
			}
			if (findelementBy.equals("by_xpath")) {
				Select item = new Select(driver.findElement(By.xpath(expression)));
				item.selectByValue(data);
			}
			if (findelementBy.equals("by_classname")) {
				Select item = new Select(driver.findElement(By.className(expression)));
				item.selectByValue(data);
			}
			// E_OpBrowser.driver.switchTo().defaultContent();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}

	/**
	 * 按钮，超链接等，单击
	 * 
	 * @param dr
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void clickButtonLink(WebDriver driver, String findelementBy, String expression, String data) {
		try {
			if (findelementBy.equals("by_name")) {
				driver.findElement(By.name(expression)).click();

			}
			if (findelementBy.equals("by_id")) {
				driver.findElement(By.id(expression)).click();

			}
			if (findelementBy.equals("by_xpath")) {
				;
				driver.findElement(By.xpath(expression)).click();

			}
			if (findelementBy.equals("by_classname")) {
				driver.findElement(By.className(expression)).click();

			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}

	/**
	 * 操作单选框
	 * 
	 * @param dr
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void clickRadioBox(WebDriver driver, String findelementBy, String expression, String data) {
		try {
			if (findelementBy.equals("by_name")) {
				WebElement RadioBox = driver.findElement(By.name(expression));
				// 判断某个单选框是否已经被选择
				boolean isSelect = RadioBox.isSelected();
				if (!isSelect) {
					RadioBox.click();
				}
				// 获取元素属性
				// RadioBox.getAttribute("value");
			}
			if (findelementBy.equals("by_id")) {
				WebElement RadioBox = driver.findElement(By.id(expression));
				// 判断某个单选框是否已经被选择
				boolean isSelect = RadioBox.isSelected();
				if (!isSelect) {
					RadioBox.click();
				}

			}
			if (findelementBy.equals("by_xpath")) {
				WebElement RadioBox = driver.findElement(By.xpath(expression));
				// 判断某个单选框是否已经被选择
				boolean isSelect = RadioBox.isSelected();
				if (!isSelect) {
					RadioBox.click();
				}

			}
			if (findelementBy.equals("by_classname")) {
				WebElement RadioBox = driver.findElement(By.className(expression));
				// 判断某个单选框是否已经被选择
				boolean isSelect = RadioBox.isSelected();
				if (!isSelect) {
					RadioBox.click();
				}
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}

	/**
	 * 操作多选框
	 * 
	 * @param dr
	 * @param findelementBy
	 * @param expression
	 * @param data
	 */
	public static void clickCheckBox(WebDriver driver, String findelementBy, String expression, String data) {
		try {
			if (findelementBy.equals("by_name")) {
				@SuppressWarnings("unchecked")
				List<WebElement> search_type = (ArrayList<WebElement>) driver.findElement(By.name(expression));
				for (WebElement ele : search_type) {
					ele.click();
					Thread.sleep(100);
				}
				// 获取元素属性
				// RadioBox.getAttribute("value");
			}
			if (findelementBy.equals("by_id")) {
				@SuppressWarnings("unchecked")
				List<WebElement> search_type = (ArrayList<WebElement>) driver.findElement(By.id(expression));
				for (WebElement ele : search_type) {
					ele.click();
					Thread.sleep(100);
				}

			}
			if (findelementBy.equals("by_xpath")) {
				@SuppressWarnings("unchecked")
				List<WebElement> search_type = (ArrayList<WebElement>) driver.findElement(By.xpath(expression));
				for (WebElement ele : search_type) {
					ele.click();
					Thread.sleep(100);
				}

			}
			if (findelementBy.equals("by_classname")) {
				@SuppressWarnings("unchecked")
				List<WebElement> search_type = (ArrayList<WebElement>) driver.findElement(By.className(expression));
				for (WebElement ele : search_type) {
					ele.click();
					Thread.sleep(100);
				}
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}

	// JS点击
	public static void executeJSClick(WebDriver driver, String findelementBy, String expression, String data) {
		String jsString = "";
		try {
			if (findelementBy.equals("by_name")) {
				jsString = "document.getElementsByName('" + expression + "')[0].click() ";

			}
			if (findelementBy.equals("by_id")) {
				jsString = "document.getElementById('" + expression + "').click() ";

			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(jsString);
	}

	/**
	 * 设置定位页面元素的超时时间
	 * 
	 * @param second
	 * @return
	 */
	public static boolean setTimeOut(WebDriver driver, int second) {
		try {
			driver.manage().timeouts().implicitlyWait(second, TimeUnit.SECONDS);
			return true;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		}
	}

	/**
	 * 切换窗口
	 * 
	 * @param windowTtitle
	 */
	public void switchToWindow(WebDriver driver, String windowTtitle) {
		Set<String> windowHandles = driver.getWindowHandles();
		for (String handler : windowHandles) {
			driver.switchTo().window(handler);
			String title = driver.getTitle();
			if (windowTtitle.equals(title)) {
				break;
			}
		}
	}
	
	/**
	 * 5、判断弹出框
	 * @return
	 */
	public static boolean isAlertPresent(WebDriver driver){
	try {
		Alert javascriptAlert = driver.switchTo().alert();
	return true;

	} catch (NoAlertPresentException Ex) {
	return false;
	}
	}

	
	/**
	 * 6、接受弹出框
	 */
	public static void acceptAlert(WebDriver driver){
	if(isAlertPresent(driver)){
		Alert javascriptAlert = driver.switchTo().alert();
		javascriptAlert.accept();
	}
	}

	
	/**
	 * 7、取消弹出框
	 */
	public static void dimissAlert(WebDriver driver){
		if(isAlertPresent(driver)){
			Alert javascriptAlert = driver.switchTo().alert();
			javascriptAlert.dismiss();
		}
	}

	
	/**
	 * 8、获取弹出内容
	 * @return
	 */
	public static String getAlertText(WebDriver driver){
	String text = null ;
	if(isAlertPresent(driver)){
		Alert javascriptAlert = driver.switchTo().alert();
		text = javascriptAlert.getText();
	}else{
	//todo:log;
	}
	return text;
	}
	/**
	 * 切换窗口-根据frameid
	 * 
	 * @param driver
	 * @param frameId
	 */
	public static void switchToFrame(WebDriver driver, String frameId) {
		driver.switchTo().frame(frameId);
	}

	/**
	 * 切换窗口-根据frame index
	 * 
	 * @param driver
	 * @param index
	 */
	public static void switchToFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	/**
	 * 截屏
	 * 
	 * @param driver
	 */
	public static void screenShot(WebDriver driver) {

		String dir_name = "screenshot";

		if (!(new File(dir_name).isDirectory())) {

			new File(dir_name).mkdir();

		}
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd-HHmmss");

		String time = sdf.format(new Date());

		try {

			File source_file = (File) (((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE));// 执行截屏

			FileUtils.copyFile(source_file, new File(dir_name + File.separator + time + ".png"));

		} catch (IOException e) {

			e.printStackTrace();

		}

	}
}
