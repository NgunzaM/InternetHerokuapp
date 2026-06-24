package baseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BaseTest {

    private WebDriver driver;
    String BASEURL="https://the-internet.herokuapp.com";

    @Test
    public void setUp(){
        driver = new ChromeDriver();
        driver.get(BASEURL);
        driver.manage().window().maximize();
        System.out.println("screen title" + driver.getTitle());

    }
}
