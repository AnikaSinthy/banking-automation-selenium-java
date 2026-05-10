import Locators.Locators;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void login() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);

//        loginPage.performLogin("azad518","");

        loginPage.enterUsername("azad518");
        loginPage.enterPassword("Abcd@1234");
//        loginPage.enterCaptcha();
        loginPage.clickLoginButton();
        loginPage.accountInformationButton();
        loginPage.clickAccountList();
        loginPage.clickSearch("TANIA");
        loginPage.clickDetail();
        loginPage.clickClose();
        loginPage.clickStatement();
        loginPage.scrollBottom();
        loginPage.clickStatementButton();
        loginPage.openAccount();
        loginPage.typeOfAccount();
        loginPage.enterAccountType("SSP Account");
        loginPage.clickTenure();
        loginPage.enterTenure("2 Years");
        loginPage.clickOpenAccount();
        loginPage.enterOpenAccount("0421130003733 - DEPOSIT");
        loginPage.clickAmount();
        loginPage.selectAmountDropdown("500");
        loginPage.clickAutoDebit();
        loginPage.clickCondition();
        loginPage.clickSubmitButton();
        loginPage.clickConfirmButton();

    }

}
