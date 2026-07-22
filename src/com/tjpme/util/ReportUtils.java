package com.tjpme.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

import com.tjpme.Bean.TestResultsBean;
import com.tjpme.Bean.TestStepResultsBean;

public class ReportUtils {

	static StringBuilder tableHtml = new StringBuilder();

	public static void WriteHtmlReport(List<TestResultsBean> reportResult) {
		// 读取报告模板
		String tempHtml = readToString("src/ReportTemplate.html");
		// 遍历输出报告
		Iterator<TestResultsBean> trbIter= reportResult.iterator();
		int i=0;
		while(trbIter.hasNext())
		{
			TestResultsBean tmp = trbIter.next();
			i++;
			tableHtml.append(createTR(tmp,i));
		}
		tempHtml=tempHtml.replace("#table_cell_data", tableHtml.toString());
		WriteStringToFile(tempHtml);
		// 浏览器打开报告
	}

	private static String readToString(String fileName) {
		String encoding = "UTF-8";
		File file = new File(fileName);
		Long filelength = file.length();
		byte[] filecontent = new byte[filelength.intValue()];
		try {
			FileInputStream in = new FileInputStream(file);
			in.read(filecontent);
			in.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		try {
			return new String(filecontent, encoding);
		} catch (UnsupportedEncodingException e) {
			System.err.println("The OS does not support " + encoding);
			e.printStackTrace();
			return null;
		}
	}

	private static String createTR(TestResultsBean trb, int i) {
		StringBuilder sbu = new StringBuilder();
		sbu.append("<tr>");
		sbu.append("<td class=\"table_hl\" width=\"15%\">" + trb.getTestSuiteId() + "</td>");
		sbu.append("<td class=\"table_hl\" width=\"15%\">" + trb.getDescription() + "</td>");
		sbu.append("<td class=\"table_hl\" width=\"10%\">" + trb.getExpectedresult() + "</td>");
		sbu.append("<td class=\"table_hl\" width=\"10%\">" + trb.getActualresult() + "</td>");
		sbu.append("<td class=\"table_hl\" width=\"30%\">");
		String a1 = "a" + i;
		sbu.append("<div  onclick = show(\"" + a1 + "\")>[+]点击查看</div>");
		sbu.append("<div id=" + a1 + " style=\"display:none\">");
		/**
		 * <div onclick = show("a1")>[+]点击查看</div>
		 * <div id=a1 style="display:none">
		 * <li>TS_001 >> 输入用户名 >> admincw</li>
		 * <li>TS_002 >> 输入密码 >> 123qweasd</li>
		 * <li>TS_003 >> 点击登录按钮</li>
		 * </div>
		 */
		sbu.append(createDIV(trb.getTsd()));
		sbu.append("</div>");
		sbu.append("</td>");
		sbu.append("<td class=\"table_hl\" width=\"10%\">"+trb.getExcutetime()+"</td>");
		sbu.append("</tr>");

		return sbu.toString();
	}

	private static String createDIV(List<TestStepResultsBean> tsrb) {
		StringBuilder sbu = new StringBuilder();
		Iterator<TestStepResultsBean> tsrbIter = tsrb.iterator();
		while (tsrbIter.hasNext()) {
			TestStepResultsBean tmp = tsrbIter.next();
			sbu.append("<li>" + tmp.Ts_id + " >> " + tmp.Ts_description + "  >> " + tmp.Ts_data + " </li>");
		}
		return sbu.toString();
	}

	public static void WriteStringToFile(String content) {
		try {
			String filename = "logs\\" + getYearMonthDayHourMinuteSecond(System.currentTimeMillis()) + "Report.html";
			FileOutputStream fos = new FileOutputStream(filename);
			fos.write(content.getBytes());
			fos.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static String getYearMonthDay(long timeMillis) {
		Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
		calendar.setTimeInMillis(timeMillis);
		int year = calendar.get(Calendar.YEAR);

		int month = calendar.get(Calendar.MONTH) + 1;
		String mToMonth = null;
		if (String.valueOf(month).length() == 1) {
			mToMonth = "0" + month;
		} else {
			mToMonth = String.valueOf(month);
		}

		int day = calendar.get(Calendar.DAY_OF_MONTH);
		String dToDay = null;
		if (String.valueOf(day).length() == 1) {
			dToDay = "0" + day;
		} else {
			dToDay = String.valueOf(day);
		}
		return year + "-" + mToMonth + "-" + dToDay;
	}

	public static String getYearMonthDayHourMinuteSecond(long timeMillis) {
		Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
		calendar.setTimeInMillis(timeMillis);
		int year = calendar.get(Calendar.YEAR);

		int month = calendar.get(Calendar.MONTH) + 1;
		String mToMonth = null;
		if (String.valueOf(month).length() == 1) {
			mToMonth = "0" + month;
		} else {
			mToMonth = String.valueOf(month);
		}

		int day = calendar.get(Calendar.DAY_OF_MONTH);
		String dToDay = null;
		if (String.valueOf(day).length() == 1) {
			dToDay = "0" + day;
		} else {
			dToDay = String.valueOf(day);
		}

		int hour = calendar.get(Calendar.HOUR_OF_DAY);
		String hToHour = null;
		if (String.valueOf(hour).length() == 1) {
			hToHour = "0" + hour;
		} else {
			hToHour = String.valueOf(hour);
		}

		int minute = calendar.get(Calendar.MINUTE);
		String mToMinute = null;
		if (String.valueOf(minute).length() == 1) {
			mToMinute = "0" + minute;
		} else {
			mToMinute = String.valueOf(minute);
		}

		int second = calendar.get(Calendar.SECOND);
		String sToSecond = null;
		if (String.valueOf(second).length() == 1) {
			sToSecond = "0" + second;
		} else {
			sToSecond = String.valueOf(second);
		}
		return year + "-" + mToMonth + "-" + dToDay + " " + hToHour + "-" + mToMinute + "-" + sToSecond;
	}
	public static void main(String[] args) {
		String tempHtml = readToString("src/ReportTemplate.html");
		System.out.print(tempHtml);
	}
}
