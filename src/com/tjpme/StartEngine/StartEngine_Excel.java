package com.tjpme.StartEngine;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import com.tjpme.Bean.TestResultsBean;
import com.tjpme.Bean.TestStepBean;
import com.tjpme.Bean.TestStepResultsBean;
import com.tjpme.Bean.TestSuiteBean;
import com.tjpme.ObjectRepository.Exchange.E_ObjectRepository;
import com.tjpme.TestCase.Exchange.E_OpBrowser;
import com.tjpme.TestCase.Member.M_OpBrowser;
import com.tjpme.TestCase.Selfmember.S_OpBrowser;
import com.tjpme.util.DateTimeUtils;
import com.tjpme.util.ExcelUtils;
import com.tjpme.util.ILog;
import com.tjpme.util.PropertiesTools;
import com.tjpme.util.ReportUtils;

public class StartEngine_Excel {

	public enum RunClinet {
		Exchange, Member, Selfmember, PCClinet, All
	}

	static HashMap<String, Object> currentInstanceMap = new HashMap<String, Object>();
	// 输出报告集合
	static List<TestResultsBean> reportResult = new ArrayList<TestResultsBean>();
	// 自动化测试集运行元素 交易所后台功能
	static List<TestSuiteBean> e_tsList = null;
	static HashMap<String, List<TestStepBean>> e_stepmap = null;
	static HashMap<String, List<HashMap<String, String>>> e_datamap = null;
	static HashMap<String, List<E_ObjectRepository>> e_ormap = null;
	// 自动化测试集运行元素 经纪会员后台功能
	static List<TestSuiteBean> m_tsList = null;
	static HashMap<String, List<TestStepBean>> m_stepmap = null;
	static HashMap<String, List<HashMap<String, String>>> m_datamap = null;
	static HashMap<String, List<E_ObjectRepository>> m_ormap = null;

	// 自动化测试集运行元素 自营会员后台功能
	static List<TestSuiteBean> s_tsList = null;
	static HashMap<String, List<TestStepBean>> s_stepmap = null;
	static HashMap<String, List<HashMap<String, String>>> s_datamap = null;
	static HashMap<String, List<E_ObjectRepository>> s_ormap = null;

	// 加载运行参数
	private static void LoadExcelObject() throws Exception {
		PropertiesTools pt = new PropertiesTools("app.properties");
		String p1 = pt.read("Exchange_TestSuite");
		String p2 = pt.read("Exchange_TestCase");
		String p3 = pt.read("Exchange_TestData");
		String p4 = pt.read("Exchange_ObjectRepository");
		// 加载顺序1、测试集，2、测试用例，3、测试数据，4、测试对象库
		e_tsList = ExcelUtils.getTestSuite(p1);
		e_stepmap = ExcelUtils.getTestCase(p2);
		e_datamap = ExcelUtils.getTestData(p3);
		e_ormap = ExcelUtils.getTestObject(p4);

		String p11 = pt.read("Member_TestSuite");
		String p21 = pt.read("Member_TestCase");
		String p31 = pt.read("Member_TestData");
		String p41 = pt.read("Member_ObjectRepository");
		// 加载顺序1、测试集，2、测试用例，3、测试数据，4、测试对象库
		m_tsList = ExcelUtils.getTestSuite(p11);
		m_stepmap = ExcelUtils.getTestCase(p21);
		m_datamap = ExcelUtils.getTestData(p31);
		m_ormap = ExcelUtils.getTestObject(p41);

		String p12 = pt.read("Selfmember_TestSuite");
		String p22 = pt.read("Selfmember_TestCase");
		String p32 = pt.read("Selfmember_TestData");
		String p42 = pt.read("Selfmember_ObjectRepository");
		// 加载顺序1、测试集，2、测试用例，3、测试数据，4、测试对象库
		s_tsList = ExcelUtils.getTestSuite(p12);
		s_stepmap = ExcelUtils.getTestCase(p22);
		s_datamap = ExcelUtils.getTestData(p32);
		s_ormap = ExcelUtils.getTestObject(p42);
	}

	public static void StartEngine(RunClinet type) {
		try {
			LoadExcelObject();
			switch (type) {
			case Exchange:
				StartTestCase(e_tsList);
				break;
			case Member:
				StartTestCase(m_tsList);
				break;
			case Selfmember:
				StartTestCase(s_tsList);
				break;
			case PCClinet:
				StartTestCase(s_tsList);
				break;
			case All:
				StartTestCase(s_tsList);
				break;
			default:
				break;

			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	private static void StartTestCase(List<TestSuiteBean> ee_tsList) throws Exception {

		// 执行关键字方法
		// 执行逻辑，1）遍历测试集，2）遍历测试数据集（1条测试用例步骤多次执行），3）逐条执行测试步骤
		Iterator<TestSuiteBean> it1 = ee_tsList.iterator();
		String ts_Id = "";
		if (ee_tsList.size() <= 0) {
			ILog.log("........测试集为空........");
			return;
		}
		while (it1.hasNext()) {
			// ILog.log("======11111111111111111=======");
			TestSuiteBean ts = it1.next();
			ts_Id = ts.getTestSuiteId();
			ILog.log("开始执行测试用例:" + ts_Id + ":描述：" + ts.getDescription());
			// 单独处理浏览器打开网址步骤====================================================
			if (ts_Id.endsWith("openIE")) {
				OpenBrowser(ts_Id);
				// 打开浏览器的步骤到此完毕，没有下面的详细步骤，所以跳出本次循环，直接运行下一个用例
				continue;
			}
			if (ts_Id.endsWith("closeIE")) {
				
				closeBrowser(ts_Id);
				// 关闭浏览器的步骤到此完毕，跳出本次循环
				continue;
			}
			// =======================================================================
			// 根据测试用例Id，查找测试数据，支持多列数据，执行多次测试步骤。
			List<HashMap<String, String>> iterdataList = FindTestdata(ts_Id);
			Iterator<HashMap<String, String>> iter = iterdataList.iterator();
			while (iter.hasNext()) {
				// ILog.log("======2222222222222222222=======");
				/**
				 * 与测试用例ID对应配置的测试数据集合,entry 1组有效的参数
				 */
				HashMap<String, String> entry = iter.next();

				/*
				 * 通过Excel里面的详细测试步骤，每一步操作所在的页面，来反射出来 class实例， classname是需要类全名称（+包名）
				 * 例如E_testcase_0001 所在pagename=E_loginjsp
				 * 那么classname=com.tjpme.TestCase.Exchange.E_loginjsp
				 * 我们写class类和测试用例名称，遵循下列规则
				 */
				reflectionDynamicObject(ts_Id);
				// 1条测试数据执行1次测试用例，遍历测试数据集合
				// ILog.log("======3333333333333333333=======");
				// 根据测试用例ID，查找测试的详细测试步骤集合
				List<TestStepBean> stepList = FindTestStep(ts_Id);
				// 初始化1个测试步骤的详细描述，带参数的，供测试报告输出使用
				List<TestStepResultsBean> tsr_list = new ArrayList<TestStepResultsBean>();
				// 遍历详细测试步骤
				Iterator<TestStepBean> it3 = stepList.iterator();

				String opres = "";
				while (it3.hasNext()) {
					// ILog.log("======444444444444444444=======");
					TestStepResultsBean tsd = new TestStepResultsBean();
					TestStepBean tsb = it3.next();
					// 根据测试步骤里面的PageObject 取对应控件测试数据。
					// 如果PageObject 是超链接，按钮等等非输入框是不需要测试数据的。
					String data = "";
					if (tsb.getAction_Keyword().equals("Check_Point")) {
						data = entry.get("Expected");
						opres = ActionCheckMethod(tsb.getAction_Keyword(), currentInstanceMap.get(tsb.getPageName()),
								data);
						// 记录测试结果内容包括：testcaseid,testname,testsep,testdata，预期结果，实际结果
					} else {
						data = entry.get(tsb.getPageObject());
						data = data != null ? data : "";
						String[] paras = getMethodParas(FindTestObject(ts_Id), tsb.getPageObject(), tsb.getPageName(),
								data);
						ActionMethod(tsb.getAction_Keyword(), currentInstanceMap.get(tsb.getPageName()), paras);
					}
					Thread.sleep(100);
					tsd.Ts_id = tsb.getTs_id();
					tsd.Ts_description = tsb.getDescription();
					tsd.Ts_data = data;
					tsr_list.add(tsd);
				}
				// 记录一个详细的测试步骤测试结果
				TestResultsBean trb = new TestResultsBean();
				trb.setTestSuiteId(ts_Id);
				trb.setDescription(ts.getDescription());
				trb.setExpectedresult(entry.get("Expected"));
				trb.setActualresult(opres);
				trb.setTsd(tsr_list);
				trb.setExcutetime(DateTimeUtils.getStringDate());
				reportResult.add(trb);

			}
		}
		ReportUtils.WriteHtmlReport(reportResult);
	}

	/**
	 * 根据PageName动态创建Class
	 * 
	 * @param ts_Id
	 * @return
	 * @throws ClassNotFoundException
	 * @throws InstantiationException
	 * @throws IllegalAccessException
	 */
	private static void reflectionDynamicObject(String ts_Id)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException {
		List<String> pageList = new ArrayList<String>();
		HashMap<String, List<E_ObjectRepository>> testRunObject = FindTestObject(ts_Id);
		for (String key : testRunObject.keySet()) {
			if (!pageList.contains(key)) {
				pageList.add(key);
			}
		}
		Iterator<String> iter = pageList.iterator();
		while (iter.hasNext()) {
			String pagename = iter.next();
			String classname = "";
			if (ts_Id.startsWith("E")) {
				classname += "com.tjpme.TestCase.Exchange." + pagename;
			}
			if (ts_Id.startsWith("M")) {
				classname += "com.tjpme.TestCase.Member." + pagename;
			}
			if (ts_Id.startsWith("S")) {
				classname += "com.tjpme.TestCase.Selfmember." + pagename;
			}
			if(!currentInstanceMap.containsKey(pagename))
			{
			Class<?> clz = Class.forName(classname);
			Object obj = clz.newInstance();
			ILog.log("反射class成功：" + classname);
			currentInstanceMap.put(pagename, obj);
			}
		}
	}

	/**
	 * @param testcaseId
	 */
	private static void closeBrowser(String testcaseId) {
		if (testcaseId.equals("E_closeIE")) {
			E_OpBrowser.CloseBrowser("");
		}
		if (testcaseId.equals("M_closeIE")) {

			M_OpBrowser.CloseBrowser("");
		}
		if (testcaseId.equals("S_closeIE")) {

			S_OpBrowser.CloseBrowser("");
		}
	}

	/**
	 * @param testcaseId
	 */
	private static void OpenBrowser(String testcaseId) {
		List<HashMap<String, String>> tmpList = FindTestdata(testcaseId);
		HashMap<String, String> tmpmap1 = tmpList.get(0);
		String driverType = tmpmap1.get("driverType");
		String base_url = tmpmap1.get("base_url");
		if (testcaseId.equals("E_openIE")) {
			E_OpBrowser.OpenBrowser(driverType);
			E_OpBrowser.Navigate(base_url);
		}
		if (testcaseId.equals("M_openIE")) {
			M_OpBrowser.OpenBrowser(driverType);
			M_OpBrowser.Navigate(base_url);
		}
		if (testcaseId.equals("S_openIE")) {
			S_OpBrowser.OpenBrowser(driverType);
			S_OpBrowser.Navigate(base_url);
		}
		IETestdataRemove(testcaseId);
	}

	private static List<TestStepBean> FindTestStep(String testcaseId) {
		List<TestStepBean> tmp = new ArrayList<TestStepBean>();
		try {

			String op = testcaseId.substring(0, 1);
			switch (op) {
			case "E":
				tmp = e_stepmap.get(testcaseId);
				break;
			case "M":
				tmp = m_stepmap.get(testcaseId);
				break;
			case "S":
				tmp = s_stepmap.get(testcaseId);
				break;
			case "P":
				tmp = e_stepmap.get(testcaseId);
				break;

			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return tmp;
	}

	private static List<HashMap<String, String>> FindTestdata(String testcaseId) {
		List<HashMap<String, String>> tmp = new ArrayList<HashMap<String, String>>();
		try {
			String op = testcaseId.substring(0, 1);
			switch (op) {
			case "E":
				tmp = e_datamap.get(testcaseId);
				break;
			case "M":
				tmp = m_datamap.get(testcaseId);
				break;
			case "S":
				tmp = s_datamap.get(testcaseId);
				break;
			case "P":
				tmp = e_datamap.get(testcaseId);
				break;
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return tmp;
	}

	private static void IETestdataRemove(String testcaseId) {

		try {
			String op = testcaseId.substring(0, 1);
			switch (op) {
			case "E":
				e_datamap.remove(testcaseId);
				break;
			case "M":
				m_datamap.remove(testcaseId);
				break;
			case "S":
				s_datamap.remove(testcaseId);
				break;
			case "P":
				e_datamap.remove(testcaseId);
				break;
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}

	private static HashMap<String, List<E_ObjectRepository>> FindTestObject(String testcaseId) {
		HashMap<String, List<E_ObjectRepository>> tmp = null;
		try {
			String op = testcaseId.substring(0, 1);
			switch (op) {
			case "E":
				tmp = e_ormap;
				break;
			case "M":
				tmp = m_ormap;
				break;
			case "S":
				tmp = s_ormap;
				break;
			case "P":
				tmp = e_ormap;
				break;

			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return tmp;
	}

	/**
	 * 去对象库查找，控件操作的相应参数【控件的定位方式，定位表达式，控件输入参数】
	 * 
	 * @param ee_ormap
	 * @param pageObject
	 * @param pageName
	 * @param data
	 * @return
	 */
	private static String[] getMethodParas(HashMap<String, List<E_ObjectRepository>> ee_ormap, String pageObject,
			String pageName, String data) {
		String[] paras = new String[3];
		// 获取指定页面对象库
		List<E_ObjectRepository> obList = ee_ormap.get(pageName);
		Iterator<E_ObjectRepository> it1 = obList.iterator();
		while (it1.hasNext()) {
			E_ObjectRepository eor = it1.next();
			if (eor.getPageObject().trim().equals(pageObject)) {
				paras[0] = eor.getFindElementBy();
				paras[1] = eor.getExpression();
				paras[2] = data;
				break;
			}

		}
		return paras;
	}

	/**
	 * 
	 * @param MethodName
	 * @param o
	 *            调用此方法的对象
	 * @param paras
	 *            调用的这个方法的参数参数列表
	 */
	public static void ActionMethod(String MethodName, Object o, Object[] paras) {
		Class<?> c[] = null;
		if (paras != null) {// 存在
			int len = paras.length;
			c = new Class[len];
			for (int i = 0; i < len; ++i) {
				// 这里不是java内置类基本数据是不支持的，请一步一步完成，可以参考我的上篇文章<Java通过反射创建对象>
				c[i] = paras[i].getClass();
			}
		}
		try {
			Method method = o.getClass().getDeclaredMethod(MethodName, c);
			method.invoke(o, paras);// 调用o对象的方法
			ILog.log("执行方法：" + MethodName);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	/**
	 * 
	 * @param MethodName
	 * @param o
	 *            调用此方法的对象
	 * @param paras
	 *            调用的这个方法的参数参数列表
	 */
	public static String ActionCheckMethod(String MethodName, Object o, Object paras) {
		try {
			Method method = o.getClass().getDeclaredMethod(MethodName, String.class);
			Object ob = method.invoke(o, paras);// 调用o对象的方法
			int re = (int) ob;
			if (re == 0) {
				return "PASS";
			}
			if (re == 1) {
				return "FAIL";
			}
			ILog.log("执行方法：" + MethodName);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return "Exception";
	}

}
