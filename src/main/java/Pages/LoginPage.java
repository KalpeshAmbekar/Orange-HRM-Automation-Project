package Pages; 
 
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.support.FindBy; 
import org.openqa.selenium.support.PageFactory; 
 
/*
On login page, we will only interact with 3 elements - username, password and login button.
That is why in this login page object class we will only store locator and methods of these 3 elements only.
With this we will test the login functionality 
*/

public class LoginPage { 
    WebDriver driver; 
    Properties prop;
    
    @FindBy(xpath="//input[@name=\"username\"]") 
    WebElement username;
 
    @FindBy(xpath="//input[@name=\"password\"]") 
    WebElement password; 
 
    @FindBy(xpath="//button[text()=\" Login \"]") 
    WebElement loginBtn; 
 
    //if you want to use @FindBy, you will have to write this method else it will give error.
    public LoginPage(WebDriver driver) { 
        this.driver = driver; 
        PageFactory.initElements(driver, this); 
    } 
 
    //method to perform on login page
    public void login(String user, String pass) {     	
    	username.sendKeys(user); 
        password.sendKeys(pass); 
        loginBtn.click(); 
    } 
} 