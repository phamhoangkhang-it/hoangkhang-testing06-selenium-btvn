import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DashboardTest {
    private WebDriver driver;
    private String DASHBOARD_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
    private String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private String username = "Admin";
    private String password = "admin123";

    @BeforeTest
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

//        Login truoc khi test
        driver.get(URL);
        Thread.sleep(5000);

        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys(username);

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys(password);

//        click nut login
        WebElement clickButton = driver.findElement(By.xpath("//button[@type='submit']"));
        clickButton.click();
        Thread.sleep(5000);
    }

    //    Test 1: Kiem tra logo trang dashboard có hiển thị không
    @Test
    public void testLogoSidebar() throws InterruptedException {
//        tìm Element chứa logo
//        !!! Nếu trong element không có infor như ID, Name, Class name
//        => tìm element cha liền kề element đang xét
        WebElement logo = driver.findElement(By.className("oxd-brand-banner"));

        Assert.assertTrue(logo.isDisplayed(), "Logo không hiển thị");
    }

    @Test
    public void testMenuRight() throws InterruptedException {
        String[] menuItem = {"Admin", "PIM", "Leave", "Time", "Recruitment",
                "My Info", "Performance", "Dashboard", "Directory", "Maintenance", "Claim", "Buzz"};


        for (String menuName : menuItem) {
            WebElement menu = driver.findElement(By.xpath("//span[text()='" + menuName + "']"));
            Assert.assertTrue(menu.isDisplayed(), "Menu " + menuName + " khong hien thi");
        }
    }

    @Test
    public void testHeaderDashboard() throws InterruptedException {
        WebElement dashboardTitle = driver.findElement(By.xpath("//h6[text()='Dashboard"));
        Assert.assertTrue(dashboardTitle.isDisplayed(), "Tieu de Dashboard khong hien thi");

        WebElement userDropdown = driver.findElement(By.className("oxd-userdropdown-tab"));
        Assert.assertTrue(userDropdown.isDisplayed(), "Dropdown khong hien thi");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
