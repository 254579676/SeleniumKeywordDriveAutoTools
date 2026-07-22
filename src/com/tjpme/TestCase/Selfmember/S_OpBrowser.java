package com.tjpme.TestCase.Selfmember;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class S_OpBrowser {
	public static WebDriver driver=null;
	//启动浏览器
	public static void OpenBrowser (String OR){
			try {
				if("chrome".equals(OR))
				{
					System.setProperty("webdriver.chrome.driver", "server/chromedriver.exe");
					driver= new ChromeDriver();
				}
				if("Ie".equals(OR))
				{
					System.setProperty("webdriver.ie.driver", "server/IEDriverServer.exe");
					driver= new InternetExplorerDriver();
				}
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS); 
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
		
			}
		}
	public static WebDriver getDriver() {
		return driver;
	}
	public static void setDriver(WebDriver driver) {
		S_OpBrowser.driver = driver;
	}
	/**
	 * 打开网址
	 * @param OR
	 */
	public static void Navigate (String OR){
		driver.get(OR);
	}
	/**
	 * 关闭浏览器
	 * @param OR
	 */
	public static void CloseBrowser (String OR){
		driver.switchTo().defaultContent();
		driver.quit();
	}
}
