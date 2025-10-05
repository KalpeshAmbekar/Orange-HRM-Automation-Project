package Pages; 
 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.support.FindBy; 
import org.openqa.selenium.support.PageFactory; 
 
/*
Click on Leave
Click on Apply
Check if leave is available or not by extracting leave message
*/


public class LeavePage { 
    WebDriver driver; 
    
    public LeavePage(WebDriver driver) { 
        this.driver = driver; 
        PageFactory.initElements(driver, this); 
    } 
    
    @FindBy(xpath="//a[text()=\"Apply\"]") 
    WebElement applyLeave; 
 
    @FindBy(xpath="//p[text()=\"No Leave Types with Leave Balance\"]") 
    WebElement leavemsg; 
 
 
 
    public String applyLeave() { 
        applyLeave.click(); 
        String msg = leavemsg.getText();
        return msg;
} 
}