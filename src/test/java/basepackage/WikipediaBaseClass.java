package basepackage;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class WikipediaBaseClass {
	public static WebDriver driver;
	public ExtentTest test;
	public ExtentReports extent;
	@BeforeTest
	public void reportsetUp()
	{
	ExtentSparkReporter reporter = new ExtentSparkReporter("./Report/wikipediareport.html");
	extent = new ExtentReports();
	extent.attachReporter(reporter);
	extent.setSystemInfo("Host Name","Local Host");
	extent.setSystemInfo("os","Windows10");
	extent.setSystemInfo("Tester Name","Surya");
	extent.setSystemInfo("Browser name","chrome");
	}
	@BeforeClass
	public void setUp(){
	driver = new ChromeDriver();
	driver.get("https://www.wikipedia.org/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	@BeforeMethod
	public void startTest(Method method){
	test = extent.createTest(method.getName());
	}
	@AfterMethod
	public void browserClose(ITestResult result)
	{
	if(result.getStatus()==ITestResult.FAILURE)
	{
	test.log(Status.FAIL, "test case failed is "+result.getName());
	test.log(Status.FAIL, "test case failed is "+result.getThrowable());}
	else if(result.getStatus()==ITestResult.SKIP){
	test.log(Status.SKIP, "test case skipped is"+result.getName());}
	else if(result.getStatus()==ITestResult.SUCCESS){
	test.log(Status.PASS, "test case passed is "+result.getName());}}
	@AfterTest
	public void tearDown(){
	extent.flush();
	driver.quit();
	}
	}
			
			


