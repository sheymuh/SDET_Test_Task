package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class FormFieldsPage extends BasePage {
    @FindBy(id = "name-input")
    private WebElement nameField;

    @FindBy(css = "input[type='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@value='Milk']")
    private WebElement milkCheckbox;

    @FindBy(xpath = "//input[@value='Coffee']")
    private WebElement coffeeCheckbox;

    @FindBy(id = "color3")
    private WebElement yellowRadio;

    @FindBy(id = "automation")
    private WebElement automationDropdown;

    @FindBy(css = "#email")
    private WebElement emailField;

    @FindBy(id = "message")
    private WebElement messageField;

    @FindBy(xpath = "//label[text()='Automation tools']/following-sibling::ul/li")
    private List<WebElement> automationTools;

    @FindBy(css = ".custom_btn")
    private WebElement submitButton;

    public FormFieldsPage(WebDriver driver) {
        super(driver);
    }

    public FormFieldsPage enterName(String name) {
        nameField.sendKeys(name);
        return this;
    }

    public FormFieldsPage enterPassword(String password) {
        passwordField.sendKeys(password);
        return this;
    }

    public FormFieldsPage selectDrink(String... drinks) {
        for (String drink : drinks) {
            if (drink.equalsIgnoreCase("Milk")) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", milkCheckbox);
            }
            if (drink.equalsIgnoreCase("Coffee")) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", coffeeCheckbox);
            }
        }
        return this;
    }

    public FormFieldsPage selectColor(String color) {
        if (color.equalsIgnoreCase("Yellow")) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", yellowRadio);
        }
        return this;
    }

    public FormFieldsPage selectAutomationOption(String value) {
        automationDropdown.sendKeys(value);
        return this;
    }

    public FormFieldsPage enterEmail(String email) {
        emailField.sendKeys(email);
        return this;
    }

    public FormFieldsPage fillMessageWithAutomationToolsInfo() {
        List<String> toolNames = automationTools.stream()
                .map(WebElement::getText)
                .toList();

        int count = toolNames.size();

        String longestTool = toolNames.stream()
                .max((t1, t2) -> Integer.compare(t1.length(), t2.length()))
                .orElse("");

        String message = String.format("Number of tools: %d, longest: %s", count, longestTool);
        messageField.sendKeys(message);

        return this;
    }

    public void submit() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);
    }

    public String getAlertText() {
        return wait.until(ExpectedConditions.alertIsPresent()).getText();
    }

    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    public boolean isAlertPresent() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
