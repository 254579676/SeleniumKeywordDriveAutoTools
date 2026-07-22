package com.tjpme.util;

import java.io.File;

import java.text.MessageFormat;
import java.util.Iterator;
import java.util.LinkedList;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import com.tjpme.Bean.ActionSelect;

public class XmlReader {

	private static Element rootElement;
	
	public static void LoadXML() {
        SAXReader reader = new SAXReader();
        try {
        	Document document = reader.read(new File("src/com/tjpme/ObjectRepository.xml"));
            ILog.log("记载对象库文件ObjectRepository.xml");
            rootElement = document.getRootElement();     
            }
        catch (DocumentException e) {
            
            e.printStackTrace();
        }
	}
	
	public static LinkedList<ActionSelect> getPageChildrenElememnt(String Id)
	{
		LinkedList<ActionSelect> arrList= new LinkedList<ActionSelect>();
		String xpath=MessageFormat.format("//page[@id='{0}']",Id);
		Element pageElem = (Element)rootElement.selectSingleNode(xpath);
		@SuppressWarnings("unchecked")
		Iterator<Element> it = pageElem.elementIterator();
		while(it.hasNext()) {
			ActionSelect as = new ActionSelect();
            Element item = it.next();
            as.setByType(item.attributeValue("by"));
            as.setItem_id(item.attributeValue("Id"));
            as.setByValue(item.getTextTrim());
            arrList.add(as);
		}
		return arrList;
	}
	
	public static LinkedList<String> getAllPageId()
	{
		LinkedList<String> arrList= new LinkedList<String>();
		
		Element pageElem = (Element)rootElement.selectNodes("//Page");
		@SuppressWarnings("unchecked")
		Iterator<Element> it = pageElem.elementIterator();
		while(it.hasNext()) {
			String as = new String();
            Element item = it.next();
            as=item.attributeValue("id");
            arrList.add(as);
		}
		return arrList;
	}
}
