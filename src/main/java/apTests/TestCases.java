
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.bytebuddy.asm.Advice.Enter;
//Selenium Imports
import java.util.logging.Level;
import org.apache.commons.lang3.SystemUtils;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.wikipedia.org/");
        System.out.println(driver.getCurrentUrl().contains("wikipedia")? "Test case 1 : PASS":"Test case 1 Fail");
    }
    public void testCase02() {
        System.out.println("Start Test case: testCase02");
    
        WebElement header = driver.findElementByXPath("//span[contains(text(),'Wikipedia')]");
        String headerString = header.getText();
        System.out.println(
            headerString.toLowerCase().contains("wikipedia")
                ? "Test case 2 - Header: pass"
                : "Test case 2 - Header : fail"
        );
    
        List<WebElement> footerLinks =
            driver.findElementsByXPath("//*[@id='www-wikipedia-org']/footer/p/small/a");
    
        boolean term = false;
        boolean policy = false;
    
        for (WebElement element : footerLinks) {
            String text = element.getText().toLowerCase();
    
            if (text.contains("terms of use")) {
                term = true;
            }
            if (text.contains("privacy policy")) {
                policy = true;
            }
        }
    
        System.out.println(term ? "Test case 2 - term: pass" : "Test case 2 - term: fail");
        System.out.println(policy ? "Test case 2 - policy: pass" : "Test case 2 - policy: fail");
    }
    

public void testCase03() {
System.out.println("start of test case : testCase03");
WebElement search = driver.findElementById("searchInput");
search.click();
search.sendKeys("apple");
List<WebElement> links =
        driver.findElementsByXPath("//*[@id='typeahead-suggestions']//a");
for (WebElement element : links) {
    String href = element.getAttribute("href").toLowerCase();
    if (href.contains("apple_inc")) {
        element.click();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        break;
    }
}

WebElement stev = driver.findElementByXPath("//table[contains(@class,'infobox')]//th[contains(text(),'Found')]/following-sibling::td//a[contains(text(),'Steve Jobs')]");
boolean stevname = stev.getText().equals("Steve Jobs");
System.out.println(stevname ? "Test case 3 : pass" : "Test case 3 : fail");
}


public void testCase04() {
    System.out.println("Start Test case: testCase04");

    driver.get("https://www.wikipedia.org/");

    WebElement search = driver.findElementById("searchInput");
    search.click();
    search.sendKeys("microsoft");

    List<WebElement> links =
    driver.findElementsByXPath("//*[@id='typeahead-suggestions']//a");
for (WebElement element : links) {
String href = element.getAttribute("href").toLowerCase();
if (href.contains("microsoft")) {
    element.click();
    driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    break;
}
}
WebElement bill = driver.findElementByXPath("//table[contains(@class,'infobox')]//th[contains(text(),'Founder')]/following-sibling::td//a[contains(text(),'Bill Gates')]");
boolean billname = bill.getText().equals("Bill Gates");
System.out.println(billname ? "Test case 4 - bill gate founder: pass" : "Test case 4 - bill gate founder: fail");
    bill.click();
    driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    boolean urlCheck = driver.getCurrentUrl().contains("Bill_Gates");
    System.out.println(urlCheck ? "Test case 4 url : pass" : "Test case 4 url: fail");
}


public void testCase05() {
    System.out.println("Start Test case: testCase05");
    driver.get("https://en.wikipedia.org/");
    WebElement menuButton = driver.findElementById("vector-main-menu-dropdown-checkbox");
    menuButton.click();
    driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    WebElement aboutWiki =driver.findElementByXPath("//a[text()='About Wikipedia']");
    aboutWiki.click();
    driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    boolean aboutCheck = driver.getCurrentUrl().contains("About");
    System.out.println(aboutCheck ? "Test case 5 about: pass" : "Test case 5 about: fail");
}

}

