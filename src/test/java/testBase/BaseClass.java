package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;//log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	public  Logger logger;
	public Properties p;
	@SuppressWarnings("deprecation")
	@BeforeClass(groups={"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException
	{	
		
		
		//loading config.properties
		FileReader file = new FileReader("./src/test/resources/config.properties");
		p= new Properties();
		p.load(file);
		
		logger =LogManager.getLogger(this.getClass());
		
		//for grid selenium
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilities = new DesiredCapabilities();
					
				
		
		//os
		if(os.equalsIgnoreCase("windows"))
		{
			capabilities.setPlatform(Platform.WIN11);
			
		}
		else if(os.equalsIgnoreCase("mac"))
		{
			capabilities.setPlatform(Platform.MAC);
			
		}
		else
		{
			System.out.println("No matching os");
		}

		
				
		
		//browser
		
		switch(br.toLowerCase())
		{
		case "chrome": capabilities.setBrowserName("chrome");break;
		case "edge": capabilities.setBrowserName("MicrosoftEdge");break;
		default: System.out.println("No matching browser"); return;
		}
		driver= new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
				
				}
		
		
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{
		switch(br.toLowerCase())
		{
		case "chrome" :driver=new ChromeDriver();break;
		default :System.out.println("invalid browser name ...."); return ;
		} 
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
	}
	@AfterClass(groups={"Sanity","Regression","Master"})
	public void tearDown() 
	{
		
		driver.quit();
	}
	
	
	public String randomeString()
	{
		String generatedstring = RandomStringUtils.randomAlphabetic(5);
		return generatedstring;
		
	}
	
	public String randomeNumber()
	{
		String generatedstring = RandomStringUtils.randomNumeric(10);
		return generatedstring;
	}
	public String randomeAlphaNumeric() {
		String generatedstring = RandomStringUtils.randomAlphabetic(5);
		String generatednumber = RandomStringUtils.randomNumeric(3);
		return (generatedstring+"@"+generatednumber);
		}
	
	
	public static String captureScreen(String tname) {
		String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\screenshot\\" +tname + "_" + timeStamp +".png";
		File targetFile = new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		return targetFilePath;
		
	}
}
/* below command to make machine as hub
java -jar selenium-server-4.15.0.jar hub
n below command to make machine as node
java -jar selenium-server-4.15.0.jar node -- hub http://<hub-ip>:4444*/

//token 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