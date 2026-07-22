package com.tjpme.RunScript;

import java.io.IOException;
import java.io.InputStream;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

import com.tjpme.StartEngine.StartEngine_Excel;
import com.tjpme.StartEngine.StartEngine_Excel.RunClinet;

public class Runtest {
	//static CookieStore cookieJar=null;
	//static CookieManager manager=null;
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		try {
			StartEngine_Excel.StartEngine(RunClinet.Exchange);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			
			e.printStackTrace();
		}
		/*String urlString = "http://java.sun.com";
		
		if(cookieJar==null){
			manager = new CookieManager();
		}
		else{
			manager = new CookieManager(cookieJar,CookiePolicy.ACCEPT_ALL);
		}
	    CookieHandler.setDefault(manager);
	    URL url = new URL(urlString);
	    URLConnection connection = url.openConnection();
	    Object obj = connection.getContent();
	    url = new URL(urlString);
	    connection = url.openConnection();
	    obj = connection.getContent();
	    cookieJar = manager.getCookieStore();
	    List<HttpCookie> cookies = cookieJar.getCookies();
	    for (HttpCookie cookie : cookies) {
	      System.out.println(cookie);
	    }*/
	       
	}

}
