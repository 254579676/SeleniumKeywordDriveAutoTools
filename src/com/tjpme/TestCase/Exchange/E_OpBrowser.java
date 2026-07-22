package com.tjpme.TestCase.Exchange;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import com.tjpme.util.ILog;

public class E_OpBrowser {
	public static WebDriver driver = null;

	// 启动浏览器
	public static void OpenBrowser(String OR) {
		try {
			Runtime runTime = Runtime.getRuntime();

			// 如果使用了ie浏览器和driver
			// runTime.exec("tskill iexplore");
			runTime.exec("tskill IEDriverServer");

			// chrome浏览器和driver
			// runTime.exec("tskill chrome");
			runTime.exec("tskill chromedriver");
			if ("chrome".equals(OR)) {

				System.setProperty("webdriver.chrome.driver", "server/chromedriver.exe");
				driver = new ChromeDriver();
			}
			if ("Ie".equals(OR)) {
				System.setProperty("webdriver.ie.driver", "server/IEDriverServer.exe");
				driver = new InternetExplorerDriver();
			}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);  
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}

	public static WebDriver getDriver() {
		return driver;
	}

	public static void setDriver(WebDriver d) {
		driver = d;
	}

	/**
	 * 打开网址
	 * 
	 * @param OR
	 */
	public static void Navigate(String OR) {
		
		driver.get(OR);
	}

	/**
	 * 关闭浏览器
	 * 
	 * @param OR
	 */
	public static void CloseBrowser(String OR) {
		driver.quit();
		
	}
}
