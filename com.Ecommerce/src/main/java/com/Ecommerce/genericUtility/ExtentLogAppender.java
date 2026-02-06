package com.Ecommerce.genericUtility;

import java.io.Serializable;

import org.apache.logging.log4j.core.Appender;
import org.apache.logging.log4j.core.Core;
import org.apache.logging.log4j.core.Filter;
import org.apache.logging.log4j.core.Layout;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.appender.AbstractAppender;
import org.apache.logging.log4j.core.config.Property;
import org.apache.logging.log4j.core.config.plugins.Plugin;
import org.apache.logging.log4j.core.config.plugins.PluginAttribute;
import org.apache.logging.log4j.core.config.plugins.PluginFactory;
import org.apache.logging.log4j.core.layout.PatternLayout;

import com.aventstack.extentreports.Status;

@Plugin(name = "ExtentAppender", category = Core.CATEGORY_NAME, elementType = Appender.ELEMENT_TYPE)
public class ExtentLogAppender extends AbstractAppender {

	protected ExtentLogAppender(String name, Filter filter, Layout<? extends Serializable> layout) {
		super(name, filter, layout, false, Property.EMPTY_ARRAY);
	}
	
	@PluginFactory
	public static ExtentLogAppender createAppender(@PluginAttribute("name") String name) {
		
		return new ExtentLogAppender(name, null, PatternLayout.createDefaultLayout());
	}
	
	@Override
	public void append(LogEvent event) {
		
		if(ExtentTestManager.getTest() == null)
			return;
		
		String message = event.getMessage().getFormattedMessage();
		Status status;
		
		switch(event.getLevel().name()) {
		
		case "ERROR":
		case "FATAL":
			status = Status.FAIL;
			break;
			
		case "WARN":
			status = Status.WARNING;
			break;
		
		default:
			status = Status.INFO;
		}
		
		ExtentTestManager.getTest().log(status, message);
	}

}
