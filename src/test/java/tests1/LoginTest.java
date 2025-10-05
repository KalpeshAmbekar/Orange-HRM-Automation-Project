package tests1; 
 
import org.testng.annotations.*; 
import Base.BaseClass; 
import Pages.*; 
import utils.ExcelUtils; 
import com.aventstack.extentreports.ExtentReports; 
import com.aventstack.extentreports.ExtentTest; 
import utils.ExtentReportManager;
/*
Journey Flow:-

Login with valid credentials -> Check whether on dashboard -> Click on PIM Menu -> Add Employee 
    -> Click on Leave Menu -> Apply Leave -> Click on User Management -> Logout
*/



public class LoginTest extends BaseClass { 
 
    ExtentReports extent; 
    ExtentTest test; 
 
    @BeforeSuite 
    public void setupReport() { 
        extent = ExtentReportManager.getReport(); 
    } 
 
    @BeforeMethod 
    public void setup() { 
        initialization(); 
    } 
 
    @Test(dataProvider="getTestData") 
    public void fullWorkflowTest(String user, String pass, String fName, String lName, String leaveType, String role, String emp, String newUser, String userPass) { 
        test = extent.createTest("Full Workflow Test"); 
 
        // Login 
        LoginPage loginPage = new LoginPage(driver); 
        loginPage.login(user, pass);

        
        DashboardPage dashboard = new DashboardPage(driver); 
        // Dashboard check 
        if(driver.getCurrentUrl().contains("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index")) { 
            test.pass("On Dashboard page"); 
        } else { 
            test.fail("Not on Dashboard page"); 
        } 
        //just to perform once - not in journey
        dashboard.goToPIM();
        dashboard.goToLeave();
        dashboard.goToAdmin();    
   
        

        // PIM - Add Employee 
        dashboard.goToPIM();
        PIMPage pim = new PIMPage(driver); 
        pim.addEmployee(fName, lName); 
        test.info("Employee added: " + fName + " " + lName); 
         
        // Leave - Apply Leave 
        dashboard.goToLeave(); 
        LeavePage leave = new LeavePage(driver); 
        String leavemsg = leave.applyLeave(); 
        if(leavemsg=="No Leave Types with Leave Balance") {
        	System.out.println("You do not have leave to apply.");
        }
        else{
        	System.out.println("You can apply leaves.");
        }
    
        // Admin - Add User 
        
         
        UserManagementPage userPage = new UserManagementPage(driver); 
        userPage.addUser(role, emp, newUser, userPass); 
        test.info("User added: " + newUser); 
    
    }
          
        @DataProvider
        public Object[][] getTestData() throws Exception{
    	String path = "src/test/java/testdata1/TestData1.xlsx";
    	int rows = 4;
    	int columns = 9;
    	Object[][] data = new Object[rows][columns];
    	
    	for(int i=0;i<rows;i++) {
    		for(int j=0;j<columns;j++) {
    			data[i][j]=ExcelUtils.getCellData(path, "Sheet1", i+1, j);
    		}
    	}
    	return data;
    }
    

    @AfterMethod 
    public void tearDownTest() { 
        tearDown(); 
    } 
 
    @AfterSuite 
    public void flushReport() { 
        extent.flush(); 
    } 
}