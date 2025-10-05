package Pages; 
 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.support.FindBy; 
import org.openqa.selenium.support.PageFactory; 
 
/* To Do
1. Click on Add Employee
2. Enter firstname
3. Enter lastname
4. Click Save button
*/

public class PIMPage { 
    WebDriver driver; 
    public PIMPage(WebDriver driver) { 
        this.driver = driver; 
        PageFactory.initElements(driver, this); 
    } 
    
    
    @FindBy(xpath="//a[text()=\"Add Employee\"]") 
    WebElement addEmployee; 
 
    @FindBy(xpath="//input[@name=\"firstName\"]") 
    WebElement firstName; 
 
    @FindBy(xpath="//input[@name=\"lastName\"]") 
    WebElement lastName; 
 
    @FindBy(xpath="//button[text()=\" Save \"]") 
    WebElement saveBtn; 
 
 
    public void addEmployee(String fName, String lName) { 
        addEmployee.click(); 
        firstName.sendKeys(fName); 
        lastName.sendKeys(lName); 
        saveBtn.click(); 
    } 
}