import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleTest {
  WebDriver driver;

  @BeforeEach
  void setUp() {
    // Selenium Manager will provide the appropriate ChromeDriver
    driver = new ChromeDriver();
  }

  @AfterEach
  void tearDown() {
    if (driver != null) driver.quit();
  }

  @Test
  void search() {
    driver.get("https://www.google.com");
    WebElement q = driver.findElement(By.name("q"));
    q.sendKeys("Selenium WebDriver", Keys.ENTER);
    Assertions.assertTrue(driver.getTitle().contains("Selenium"));
  }
}
