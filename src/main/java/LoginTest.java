import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {
    private WebDriver driver;
    private String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private String username = "Admin";
    private String password = "admin123";

    @BeforeTest
    public void setUp() {
//        Khoi tao ChromeDrive
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
//        Setup browser toan man hinh
        driver.manage().window().maximize();
    }

    //    Test case for login successfull
    @Test(priority = 1)
    public void testLoginSuccess() throws InterruptedException {
//        B1. Mo tran web
        driver.get(URL);
        Thread.sleep(3000); // doi load trang

//        B2. Nhap username
        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys(username);

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys(password);

//        click nut login
        WebElement clickButton = driver.findElement(By.xpath("//button[@type='submit']"));
        clickButton.click();
        Thread.sleep(3000);

//        kiem tra da vao duoc trang Dashboard chua
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/dashboard"), "Login fail");
    }

    @Test(priority = 2)
    public void testLoginFail() throws InterruptedException {
//        B1. Mo tran web
        driver.get(URL);
        Thread.sleep(3000); // doi load trang

//        B2. Nhap username
        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys(username);

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys("admin@123");

//        click nut login
        WebElement clickButton = driver.findElement(By.xpath("//button[@type='submit']"));
        clickButton.click();
        Thread.sleep(3000);


//        kiem tra neu login fail
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, URL, "Should stay on login page after invalid");
    }

    @AfterTest

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
