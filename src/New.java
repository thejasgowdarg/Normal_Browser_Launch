import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class New {

	public static void main(String[] args) throws Exception {
		
		   System.setProperty("webdriver.edge.driver", "C:\\Users\\Tulasikumar\\eclipse-workspace\\BrowserLaunch\\msedgedriver.exe");
           EdgeDriver driver = new EdgeDriver();
           driver.get("https://www.google.com");
           driver.manage().window().maximize();
           Thread.sleep(2000);
           System.out.println("Page title is: " + driver.getTitle());
           driver.quit();
	    }
	}
		
		

