import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AdminTest {
    private WebDriver driver;
    private String DASHBOARD_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
    private String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private String username = "Admin";
    private String password = "admin123";

    @BeforeTest()
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(URL);
        Thread.sleep(3000);

        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys(username);

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys(password);

//        click nut login
        WebElement clickButton = driver.findElement(By.xpath("//button[@type='submit']"));
        clickButton.click();
        Thread.sleep(5000);

        WebElement menu = driver.findElement(By.xpath("//span[text()='Admin']"));
        menu.click();
        Thread.sleep(2000);

    }

    @Test
    public void testHeaderAdmin() throws InterruptedException {
        WebElement dashboardTitle = driver.findElement(By.xpath("//h6[text()='User Management']"));
        Assert.assertTrue(dashboardTitle.isDisplayed(), "Tieu de Dashboard khong hien thi");
    }

    @Test
    public void testSystemUser() throws InterruptedException {
        WebElement dashboardTitle = driver.findElement(By.xpath("//h5[text()='System Users']"));
        Assert.assertTrue(dashboardTitle.isDisplayed(), "Tieu de 'System Users' khong hien thi");
    }

    @Test
    public void testSearchUser() throws InterruptedException {
        WebElement inputUserName = driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div//input"));
        inputUserName.sendKeys("User");

        WebElement clickSearchButton = driver.findElement(By.xpath("//button[@type='submit']"));
        clickSearchButton.click();
        Thread.sleep(5000);

        WebElement elementSearch = driver.findElement(By.xpath("//div[@class='oxd-table-cell oxd-padding-cell']//div[text()='Admin']"));
        Assert.assertTrue(elementSearch.isDisplayed(), "User Admin khong ton tai");

    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
