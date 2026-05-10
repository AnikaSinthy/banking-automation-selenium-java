package org.example;

import Locators.Locators;
import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {
    public RegistrationPage(WebDriver driver){
        super(driver);
//        Locators locators = new Locators();
    }
    public void clickRetailButton() throws InterruptedException {
        clickElement(Locators.retailButton);
        Thread.sleep(2000);
    }
    public void accountRegistration(String AccountNo, String userName,String email, String mobileNumber,String type, String documentNumber) throws InterruptedException {


        clickElement(Locators.AccountNumber);
        inputData(Locators.AccountNumber, AccountNo);
        Thread.sleep(2000);
        clickElement(Locators.UserName);
        inputData(Locators.UserName, userName);
        Thread.sleep(4000);
        clickElement(Locators.email);
        inputData(Locators.email, email);
        Thread.sleep(2000);
        clickElement(Locators.mobileNumber);
        inputData(Locators.mobileNumber, mobileNumber);
        Thread.sleep(2000);
        clickElement(Locators.documentType);
        selectByVisibleText(Locators.documentType,type);
        Thread.sleep(2000);
        clickElement(Locators.documentNumber);
        inputData(Locators.documentNumber,documentNumber);
        Thread.sleep(5000);
        clickElement(Locators.conditionCheckBox);
        Thread.sleep(3000);
        clickElement(Locators.RegisterButton);
        Thread.sleep(7000);


    }

}
