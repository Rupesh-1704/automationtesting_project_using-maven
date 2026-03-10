package com.maven.test.firstproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class blogspottest {
WebDriver driver;
void launch() {
	driver = new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");	
}
void signup() {
	driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Rupesh");
	driver.findElement(By.cssSelector("input[id='email']")).sendKeys("rupeshgaikwad1704@gmail.com");
	driver.findElement(By.id("phone")).sendKeys("8432584693");
	driver.findElement(By.id("textarea")).sendKeys("Hinjewadi pune 411057");
	driver.findElement(By.xpath("//label[text()='Male']")).click();
	driver.findElement(By.xpath("//input[@id='thursday']")).click();
}
void dropdown() {
	Select sel = new Select(driver.findElement(By.id("country")));
	//sel.selectByVisibleText("Canada");
	sel.selectByValue("india");
	Select clr = new Select(driver.findElement(By.id("colors")));
	clr.selectByValue("red");
	Select aml = new Select(driver.findElement(By.id("animals")));
	aml.selectByValue("elephant");
}
void datepicker1() {
	WebElement date = driver.findElement(By.xpath("//input[@id='datepicker']"));
	date.click();
	//driver.findElement(By.xpath("//input[@id='datepicker']")).click();
	date.findElement(By.xpath("//a[@data-date='17']")).click();
	//WebElement date2 = driver.findElement("");
}
void datepicker2() {
	WebElement date2 = driver.findElement(By.xpath("//input[@id='txtDate']"));
	date2.click();
//	WebElement year = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
//	year.click();
//	year = driver.findElement(By.xpath("//option[@value='2023']"));
//	year.click();
//	
//	WebElement datemonth = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']"));
//	datemonth.click();
//	WebElement month = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
//	year.click();
//	year = driver.findElement(By.xpath("//option[@value='4']"));
//	year.click();
	Select year = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
	year.selectByValue("2022");
}
public static void main(String[] args) {
	blogspottest ob = new blogspottest();
	ob.launch();
	//ob.signup();
	//ob.dropdown();
	//ob.datepicker1();
	ob.datepicker2();
}
}
