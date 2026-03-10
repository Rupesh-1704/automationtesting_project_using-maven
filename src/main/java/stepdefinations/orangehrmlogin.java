package stepdefinations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class orangehrmlogin {
WebDriver driver;
@Given("launched orangehrm login page")
public void launch() {
    driver = new ChromeDriver();
    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    
}

@When("Enter valid username and password of orangehrm")
public void credentials() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.findElement(By.name("username")).sendKeys("Admin");
    driver.findElement(By.name("password")).sendKeys("admin123");
}

@And("click on orangehrm Login button")
public void loginbtn() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    driver.findElement(By.tagName("button")).click();
}

@Then("orangehrm Redirect to dashboard")
public void validate() {
    System.out.println(driver.getCurrentUrl());
    driver.close();
}

}
