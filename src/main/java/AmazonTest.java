import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonTest {
    private WebDriver driver;
    private String AMAZON_URL = "https://www.amazon.com";


    @BeforeTest
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

//        B1: Truy cập Amazon
        driver.get(AMAZON_URL);
        WebElement btnContinue = driver.findElement(By.xpath("//button[text()='Continue shopping']"));
        btnContinue.click();

        Thread.sleep(3000);
    }

    @Test
    public void testSearchResults() throws InterruptedException {
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("adidas");

        searchBox.submit();

//        WebElement btnSearch = driver.findElement(By.id("nav-search-submit-button"));
//        btnSearch.click();

        Thread.sleep(2000);

        WebElement testResults = driver.findElement(By.xpath("//span[contains(text(),' 10,000 results for')]"));
        Assert.assertTrue(testResults.isDisplayed());
    }



    @Test()
    public void testMenOption() throws InterruptedException {
        WebElement menFilter = driver.findElement(By.xpath("//div[@class='a-checkbox a-checkbox-fancy s-navigation-checkbox aok-float-left']//input"));
        menFilter.click();
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
