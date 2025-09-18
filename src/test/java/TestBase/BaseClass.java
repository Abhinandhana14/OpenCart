package TestBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	//global declaration
		public WebDriver driver;
		public Logger logger;
		public Properties p;
		
		//setup
		@BeforeClass
		@Parameters({"OS","Browser"})
		public void setUp(String OS,String browser) throws IOException {
			
			//loading config.properties file
			FileReader file = new FileReader("./src//test//resources//config.properties");
			p = new Properties();
			p.load(file);
			
			
			logger = LogManager.getLogger(this.getClass()); //log4j2
			
			if (browser.equalsIgnoreCase("Edge")) {
				driver = new EdgeDriver();
			} else if(browser.equalsIgnoreCase("Chrome")) {
				driver = new ChromeDriver();
			} else if(browser.equalsIgnoreCase("Firefox")) {
				driver= new FirefoxDriver();
			}else {
				System.out.println("None");
			}
			
			driver.get(p.getProperty("appURL")); //reading url from property files
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		}
		
		//tear down
		@AfterClass
		public void tearDown() {
			driver.quit();
		}
		
}
