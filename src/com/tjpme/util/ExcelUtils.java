package com.tjpme.util;

import java.io.FileInputStream;

import java.io.IOException;
import java.text.DecimalFormat;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.tjpme.Bean.TestStepBean;
import com.tjpme.Bean.TestSuiteBean;
import com.tjpme.ObjectRepository.Exchange.E_ObjectRepository;

//操作Excel工具类
public class ExcelUtils {

	private static List<String> testcaseIdList = new ArrayList<String>();
	private static List<String> pageNameList = new ArrayList<String>();

	/**
	 * 获取测试集所有运行的 testcase
	 * 
	 * @param Path
	 *            Excel路径
	 * @return List<TestSuiteBean>
	 */
	public static List<TestSuiteBean> getTestSuite(String path) {
		testcaseIdList.clear();
		ILog.log("开始读取测试集："+path);
		List<TestSuiteBean> tsbList = new ArrayList<TestSuiteBean>();
		FileInputStream fis = null;

		try {
			fis = new FileInputStream(path);
			XSSFWorkbook workbook = new XSSFWorkbook(fis);
			XSSFSheet sheet = workbook.getSheet("Suite");
			int pNum=sheet.getPhysicalNumberOfRows();
			for (int i = 1; i < pNum ; i++) {
				
				ILog.log("数据条数："+ pNum );
				XSSFRow row = sheet.getRow(i);

				XSSFCell Cell1 = row.getCell(0);
				//String testSuiteId = Cell1.getStringCellValue();
				String testSuiteId = getCellValue(Cell1);
				testcaseIdList.add(testSuiteId);

				XSSFCell Cell2 = row.getCell(1);
				//String operClient = Cell2.getStringCellValue();
				String operClient = getCellValue(Cell2);
				XSSFCell Cell3 = row.getCell(2);
				//String description = Cell3.getStringCellValue();
				String description = getCellValue(Cell3);
				TestSuiteBean re = new TestSuiteBean();
				re.setTestSuiteId(testSuiteId);
				re.setOperClient(operClient);
				re.setDescription(description);
				tsbList.add(re);
				
				String pattern ="testSuiteId={0};operClient={1};description={2}";
				String returnStr = MessageFormat.format(pattern, testSuiteId,operClient,description);  
				ILog.log("TestSuiteBean数据内容："+ returnStr );
			}
		} catch (Exception e) {
			// do some thing
			ILog.log(e.toString());

		} finally {

			try {
				if (fis != null) {
					fis.close();
				}
			} catch (IOException e) {
				// do some thing
				ILog.log(e.toString());
			}
		}

		return tsbList;
	}

	/**
	 * 读取需要运行的 testcase 测试步骤
	 * 
	 * @param path
	 *            Excel路径
	 * @return HashMap<String, List<TestStepBean>> String:testcaseId
	 */
	public static HashMap<String, List<TestStepBean>> getTestCase(String path) {
		pageNameList.clear();
		ILog.log("读取需要运行的 testcase 测试步骤："+path);
		HashMap<String, List<TestStepBean>> stepmap = new HashMap<String, List<TestStepBean>>();
		FileInputStream fis = null;
        
		try {
			fis = new FileInputStream(path);
			String sheetName = "";
			XSSFWorkbook workbook = new XSSFWorkbook(fis);
			Iterator<String> tcId = testcaseIdList.iterator();// 遍历需要运行的testcase
																// sheet 页
			while (tcId.hasNext()) {
				sheetName = tcId.next();
				XSSFSheet sheet = workbook.getSheet(sheetName);
				ILog.log("testcase："+ sheetName );
				List<TestStepBean> tsbList = new ArrayList<TestStepBean>();
				if (sheet != null) {
					for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
						XSSFRow row = sheet.getRow(i);

						XSSFCell verCell1 = row.getCell(0);
						String TestSuiteId = getCellValue(verCell1);

						XSSFCell verCell2 = row.getCell(1);
						String Ts_id = getCellValue(verCell2);

						XSSFCell verCell3 = row.getCell(2);
						String ts_description = getCellValue(verCell3);

						XSSFCell verCell6 = row.getCell(3);
						String pagename = getCellValue(verCell6);
						if (!pageNameList.contains(pagename.trim())&&!pagename.isEmpty()) {
							pageNameList.add(pagename.trim());
						}

						XSSFCell verCell4 = row.getCell(4);
						String PageObject = getCellValue(verCell4);

						XSSFCell verCell5 = row.getCell(5);
						String Action_Keyword = getCellValue(verCell5);

						TestStepBean re = new TestStepBean();
						re.setTestSuiteId(TestSuiteId);
						re.setTs_id(Ts_id);
						re.setPageObject(PageObject);
						re.setAction_Keyword(Action_Keyword);
						re.setDescription(ts_description);
						re.setPageName(pagename);

						tsbList.add(re);
						
						String pattern ="testSuiteId={0};Ts_id={1};PageObject={2};Action_Keyword={3};ts_description={4};pagename={5}";
						String returnStr = MessageFormat.format(pattern, TestSuiteId,Ts_id,PageObject,Action_Keyword,ts_description,pagename);  
						ILog.log("TestStepBean数据内容："+ returnStr );
					}
				} else {
					ILog.log("未找到测试用例的sheet页：" + sheetName);
				}
				stepmap.put(sheetName, tsbList);
			}
		} catch (Exception e) {
			// do some thing
			e.printStackTrace();

		} finally {

			try {
				if (fis != null) {
					fis.close();
				}
			} catch (IOException e) {
				// do some thing
				e.printStackTrace();
			}
		}

		return stepmap;

	}

	/**
	 * 读取需要运行的 testcase 测试步骤 需要的测试数据
	 * 
	 * @param path
	 * @return HashMap<String, List<HashMap<String, String>>> String：testcaseId
	 *         ，List<HashMap<String, String>>：多个测试数据集合
	 */
	public static HashMap<String, List<HashMap<String, String>>> getTestData(String path) {
		HashMap<String, List<HashMap<String, String>>> testDatamap = new HashMap<String, List<HashMap<String, String>>>();
		FileInputStream fis = null;
		ILog.log("读取需要运行的 testcase 测试步骤 需要的测试数据："+path);
		try {
			fis = new FileInputStream(path);
			String sheetName = "";
			XSSFWorkbook workbook = new XSSFWorkbook(fis);
			Iterator<String> tcId = testcaseIdList.iterator();// 遍历需要运行的testcaseId

			// sheet 页
			while (tcId.hasNext()) {
				sheetName = tcId.next();
				ILog.log("获取测试用例的testdata："+ sheetName );
				XSSFSheet sheet = workbook.getSheet(sheetName);
				// testcase 对应的数据组合 集合
				List<HashMap<String, String>> dataListmap = new ArrayList<HashMap<String, String>>();
				// testcase 对应的数据组合
				HashMap<String, String> datamap = null;
				List<String> opList = new ArrayList<String>();
				if (sheet != null) {
					int rowNum = sheet.getPhysicalNumberOfRows();// 物理行数
					int cellNum = sheet.getRow(0).getPhysicalNumberOfCells();// 物理列数
					ILog.log("获取测试testdata 参数个数："+ (rowNum-2) );
					ILog.log("获取测试testdata 参数组合数："+ (cellNum-1) );
					// 先获取第1列参数个数name
					for (int k = 1; k < rowNum; k++) {
						XSSFRow row = sheet.getRow(k);

						XSSFCell verCell1 = row.getCell(0);
						String po = getCellValue(verCell1);
						opList.add(po);
						ILog.log("获取测试testdata参数名称："+po);
					}
					ILog.log("===================================================");
					// 从第2列开始遍历测试数据值
					for (int i = 1; i < cellNum; i++) {
						datamap = new HashMap<String, String>();
						for (int j = 1; j < rowNum; j++) {
							// testcase 对应的数据组合
							String va = getCellValue(sheet, j, i);
							datamap.put(opList.get(j - 1), va);
							ILog.log("获取测试testdata参数名称=数值："+va+"=="+opList.get(j - 1));
						}
						dataListmap.add(datamap);
						ILog.log("===================================================");
					}
					testDatamap.put(sheetName, dataListmap);
				} else {
					ILog.log("未找到测试数据sheet页：" + sheetName);
				}
			}
		} catch (Exception e) {
			// do some thing
			ILog.log(e.toString());

		} finally {

			try {
				if (fis != null) {
					fis.close();
				}
			} catch (IOException e) {
				// do some thing
				ILog.log(e.toString());
			}
		}

		return testDatamap;

	}

	/**
	 * 根据坐标取值
	 * 
	 * @param sheet
	 * @param rowx
	 * @param celly
	 * @return
	 */
	private static String getCellValue(XSSFSheet sheet, int rowx, int celly) {

		String cellV = "";
		XSSFRow row = sheet.getRow(rowx);
		XSSFCell cell = row.getCell(celly);
		cellV = getCellValue(cell);
		return cellV;

	}
	/**
	 * 读取所有需要运行的testcase中涉及到的pageObject
	 * @param path
	 * @return HashMap<String, List<E_ObjectRepository>>
	 * String:pageName
	 */
	public static HashMap<String, List<E_ObjectRepository>> getTestObject(String path) {
		HashMap<String, List<E_ObjectRepository>> obmap = new HashMap<String, List<E_ObjectRepository>>();
		List<E_ObjectRepository> obreList =null;
		FileInputStream fis = null;
		ILog.log("读取所有需要运行的testcase中涉及到的pageObject："+path);
		try {
			fis = new FileInputStream(path);
			String sheetName = "";
			XSSFWorkbook workbook = new XSSFWorkbook(fis);
			Iterator<String> tcId = pageNameList.iterator();// 遍历需要运行的testcase
															// sheet 页
			while (tcId.hasNext()) {
				sheetName = tcId.next();
				ILog.log("读取所有需要运行的testcase中涉及到的pageObject："+sheetName);
				XSSFSheet sheet = workbook.getSheet(sheetName);
				obreList= new ArrayList<E_ObjectRepository>();
				if (sheet != null) {
					for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
						XSSFRow row = sheet.getRow(i);

						XSSFCell Cell1 = row.getCell(0);
						String pageobject = getCellValue(Cell1);
						

						XSSFCell Cell2 = row.getCell(1);
						String findelementBy = getCellValue(Cell2);

						XSSFCell Cell3 = row.getCell(2);
						String expression = getCellValue(Cell3);

						E_ObjectRepository re = new E_ObjectRepository();
						re.setPageObject(pageobject);
						re.setFindElementBy(findelementBy);
						re.setExpression(expression);
						obreList.add(re);
						
						String pattern ="pageobject={0};findelementBy={1};expression={2}";
						String returnStr = MessageFormat.format(pattern, pageobject,findelementBy,expression);  
						ILog.log("pageObject数据内容："+ returnStr );
					}
				} else {
					ILog.log("未找到对象库的sheet页：" + sheetName);
				}
				obmap.put(sheetName, obreList);
			}
		} catch (Exception e) {
			// do some thing
			ILog.log(e.toString());

		} finally {

			try {
				if (fis != null) {
					fis.close();
				}
			} catch (IOException e) {
				// do some thing
				ILog.log(e.toString());
			}
		}

		return obmap;
	}
	
	/** 
	 * 对Excel的各个单元格的格式进行判断并转换 
	 */  
	private static String getCellValue(XSSFCell cell) {   
			if(cell==null)
				return "";
	        String cellValue = "";   
	        DecimalFormat df = new DecimalFormat("#");   
	        switch (cell.getCellType()) {   
	        case XSSFCell.CELL_TYPE_STRING:   
	            cellValue =cell.getRichStringCellValue().getString().trim();   
	            break;   
	        case XSSFCell.CELL_TYPE_NUMERIC:   
	            cellValue =df.format(cell.getNumericCellValue()).toString();   
	            break;   
	        case XSSFCell.CELL_TYPE_BOOLEAN:   
	            cellValue =String.valueOf(cell.getBooleanCellValue()).trim();   
	            break;   
	        case XSSFCell.CELL_TYPE_FORMULA:   
	            cellValue =cell.getCellFormula();   
	            break;   
	        default:   
	            cellValue = "";   
	        }   
	        return cellValue;   
	    }   
}
