package com.Ecommerce.genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.Properties;

/**
 * @author meenakshi 3 Feb 2026
 */
public class FileUtility {

	FileInputStream file;
	Properties p;

	public String readProperty(String filePath, String key) {
		try {
			file = new FileInputStream(filePath);
			p = new Properties();
			p.load(file);
			//throw new FileNotFoundException("File not found at specified path: " + filePath);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return p.getProperty(key);
	}

}
