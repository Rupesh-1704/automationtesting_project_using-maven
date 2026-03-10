package com.maven.test.firstproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test
public class demotestng {
WebDriver driver;
@Test(groups="smoketesting")
void glass(){
		driver=new ChromeDriver();
	}	
@Test(groups="smoketesting")
void launch() {
	System.out.println("Hello buddy i want to become a trader");
}

}
