package Pages; 
 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.support.FindBy; 
import org.openqa.selenium.support.PageFactory; 
 
/*
Check whether:-
1. Click on PIM Menu
2. Click on Leave Menu
3. Click on Admin Menu 
*/

public class DashboardPage { 
    WebDriver driver; 
  
    //setting up Page Factory
    public DashboardPage(WebDriver driver) { 
        this.driver = driver; 
        PageFactory.initElements(driver, this); 
    }
    
    
    //Element locators stored in a variable
    @FindBy(xpath="//span[text()=\"PIM\"]") 
    WebElement pimMenu; 
 
    @FindBy(xpath="//span[text()=\"Leave\"]") 
    WebElement leaveMenu; 
 
    @FindBy(xpath="//span[text()=\"Admin\"]") 
    WebElement adminMenu; 
     
    //Action methods   
    public void goToPIM() { 
        pimMenu.click(); 
    } 
 
    public void goToLeave() { 
        leaveMenu.click(); 
    } 
 
    public void goToAdmin() { 
        adminMenu.click(); 
    } 
}