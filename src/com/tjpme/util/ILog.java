package com.tjpme.util;

import org.apache.log4j.Logger;

public  class ILog extends Thread
{
	/**
	 *  
	 * @param content
	 *    
	 * @return void
	 * @throws
	 */
	public static void log(String content) {
		Logger alog = Logger.getLogger("Autolog");
		alog.debug(content);
	}
}
