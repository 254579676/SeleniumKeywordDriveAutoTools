package com.tjpme.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesTools {
	private Properties properties = new Properties();

	public Properties getProperties() {
		return properties;
	}
	private InputStream is;
	//private String path = "";

	public PropertiesTools(String name) throws IOException {
		try {
			ClassLoader loader = Thread.currentThread().getContextClassLoader();
			InputStream fin = loader.getResourceAsStream(name);			
			properties.load(fin);				
		} finally {
			if (is != null)
				is.close();
			is = null;
		}
	}
	public  String read(String key) {
		return properties.getProperty(key);
	}
}
