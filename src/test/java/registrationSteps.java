import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class registrationSteps {
    WebDriver driver;
    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

 @Given("the user is on the Ndosi website")
    public void the_user_is_on_the_ndosi_website() throws InterruptedException {
     driver.get("https://ndosisimplifiedautomation.vercel.app/");
     new WebDriverWait(driver, Duration.ofSeconds(15))
             .until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
    }
    @When("the user clicks on the login button")
    public void the_user_clicks_on_the_login_button() {
        By loginButton = By.xpath("//button[.//span[normalize-space()='Login']]");
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(loginButton))
                .click();
    }
    @When("the user clicks on the sign up button")
    public void the_user_clicks_on_the_sign_up_button() {
        By signUpButton = By.id("signup-toggle");
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(signUpButton))
                .click();
    }
    @When("the user enters the first name {string}")
    public void the_user_enters_the_first_name(String firstName) {
        By firstNameField = By.id("register-firstName");
        enterText(firstNameField, firstName);
    }
    @When("the user enters the last name {string}")
    public void the_user_enters_the_last_name(String lastName) {
        By lastNameField = By.id("register-lastName");
        enterText(lastNameField, lastName);
    }

    private void enterText(By locator, String text) {
        var field = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(locator));
        field.clear();
        field.sendKeys(text);
    }
    @When("the user enters the registration email {string}")
    public void the_user_enters_the_registration_email(String email) {
        By emailField = By.id("register-email");
        String uniqueEmail = email;
        if (email.startsWith("john.doe@")) {
            uniqueEmail = "john.doe." + System.currentTimeMillis() + "@example.com";
        }
        enterText(emailField, uniqueEmail);
    }
    @When("the user enters password {string}")
    public void the_user_enters_password(String password) {
        By passwordField = By.id("register-password");
        enterText(passwordField, password);
    }
    @When("the user enters confirm password {string}")
    public void the_user_enters_confirm_password(String confirmPassword) {//
        By confirmPasswordField = By.id("register-confirmPassword");
        enterText(confirmPasswordField, confirmPassword);
    }
    @When("the user selects a group {string}")
    public void the_user_selects_a_group(String group) {
        By groupDropdown = By.id("register-group");
        var dropdown = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(groupDropdown));
        new Select(dropdown).selectByVisibleText(group.trim());
    }
    @When("the user clicks on the register button")
    public void the_user_clicks_on_the_register_button() {
        By registerButton = By.id("register-submit");
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(registerButton))
                .click();
    }
    @Then("the user should receive a message {string}")
    public void the_user_should_receive_a_message(String expectedMessage) {
        String actualMessage;
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            actualMessage = alert.getText().replaceAll("\\s+", " ").trim();
            alert.accept();
        } catch (org.openqa.selenium.TimeoutException ignored) {
            By messageLocator = By.cssSelector("[role='alert'], .alert");
            var messageElement = new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(ExpectedConditions.visibilityOfElementLocated(messageLocator));
            actualMessage = messageElement.getText().replaceAll("\\s+", " ").trim();
        }
        Assert.assertEquals(actualMessage, expectedMessage.replaceAll("\\s+", " ").trim(),
                "The message displayed by the website did not match the expected message.");
        ((JavascriptExecutor) driver).executeScript(
                "const banner = document.createElement('div');" +
                "banner.textContent = arguments[0];" +
                "banner.setAttribute('role', 'status');" +
                "banner.style.cssText = 'position:fixed; z-index:2147483647; top:16px; left:50%; " +
                "transform:translateX(-50%); max-width:80vw; padding:16px 24px; " +
                "background:#fff; color:#111; border:2px solid #333; border-radius:6px; " +
                "box-shadow:0 4px 12px rgba(0,0,0,.3); font: bold 16px sans-serif; text-align:center;';" +
                "document.body.appendChild(banner);",
                actualMessage);
    }
    @After
    public void tearDown() throws InterruptedException {
        if (driver != null) {
            try {
                Thread.sleep(15000);
            } finally {
                driver.quit();
                driver = null;
            }
        }
    }
}
