package Pages; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.support.FindBy; 
import org.openqa.selenium.support.PageFactory; 
public class UserManagementPage { 
WebDriver driver; 
@FindBy(id="btnAdd") 
WebElement addUserBtn; 
@FindBy(id="systemUser_userType") 
WebElement userRole; 
@FindBy(id="systemUser_employeeName_empName") 
WebElement empName; 
 
    @FindBy(id="systemUser_userName") 
    WebElement userName; 
 
    @FindBy(id="systemUser_password") 
    WebElement password; 
 
    @FindBy(id="systemUser_confirmPassword") 
    WebElement confirmPassword; 
 
    @FindBy(id="btnSave") 
    WebElement saveBtn; 
 
    public UserManagementPage(WebDriver driver) { 
        this.driver = driver; 
        PageFactory.initElements(driver, this); 
    } 
 
    public void addUser(String role, String emp, String user, String pass) { 
        addUserBtn.click(); 
        userRole.sendKeys(role); 
        empName.sendKeys(emp); 
        userName.sendKeys(user); 
        password.sendKeys(pass); 
        confirmPassword.sendKeys(pass); 
        saveBtn.click(); 
    } 
}