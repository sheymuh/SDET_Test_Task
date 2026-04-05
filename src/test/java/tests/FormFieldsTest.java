package tests;

import pages.FormFieldsPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import java.time.Duration;


public class FormFieldsTest {
    private WebDriver driver;
    private FormFieldsPage formPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://practice-automation.com/form-fields/");
        formPage = new FormFieldsPage(driver);
    }

    @Test
    @Description("Позитивный тест-кейс: заполнение формы и проверка alert")
    public void testPositiveFormSubmission() {
        formPage
                .enterName("LeBron James")
                .enterPassword("password")
                .selectDrink("Milk", "Coffee")
                .selectColor("Yellow")
                .selectAutomationOption("Yes")
                .enterEmail("lejames@gmail.com")
                .fillMessageWithAutomationToolsInfo();

        takeScreenshot("Form filled successfully before submission");

        formPage.submit();

        String alertText = formPage.getAlertText();
        Assert.assertEquals(alertText, "Message received!");
        formPage.acceptAlert();
    }

    @Test
    @Description("Негативный тест-кейс: пустое поле Name")
    public void testNegativeEmptyName() {
        formPage
                .enterPassword("password")
                .selectDrink("Milk", "Coffee")
                .selectColor("Yellow")
                .selectAutomationOption("Yes")
                .enterEmail("lejames@gmail.com")
                .fillMessageWithAutomationToolsInfo();

        takeScreenshot("Negative test: Name isn't filled");

        formPage.submit();

        Assert.assertFalse(formPage.isAlertPresent(), "Alert не должен появляться при пустом Name");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshot("Test failed: " + result.getName());
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @Attachment(value = "Screenshot: {0}", type = "image/png")
    public byte[] takeScreenshot(String description) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
