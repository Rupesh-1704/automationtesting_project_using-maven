package com.maven.test.firstproject;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class readingexternalfile {
@Test
void fileread() throws IOException {
	FileReader fr = new FileReader("C:\\Users\\Admin\\Downloads\\workspace\\firstproject\\websites.properties");
	
	Properties pr = new Properties();
	pr.load(fr);
	
	ChromeDriver driver = new ChromeDriver();
	driver.get(pr.getProperty("orangehrm"));
	driver.manage().window().maximize();
	driver.close();
	
}
}
