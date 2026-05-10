package org.example;

import Locators.Locators;
import org.apache.commons.io.ThreadUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver){
        super(driver);
        Locators locators = new Locators();
    }
    public void enterUsername(String data) throws InterruptedException {
        inputData(Locators.userName, data);
        Thread.sleep(2000);
    }
    public void enterPassword(String data) throws InterruptedException {
        inputData(Locators.password, data);
        Thread.sleep(6000);
    }
//    public void enterCaptcha(String data){
//        inputData(Locators.Captcha, data);
//    }
    public void clickLoginButton() throws InterruptedException {
        clickElement(Locators.loginButton);
        Thread.sleep(2000);
    }

    public void performLogin(String username,String password){
        inputData(Locators.userName,username);
        inputData(Locators.password,password);
        clickElement(Locators.loginButton);
    }

    public void accountInformationButton() throws InterruptedException {
        clickElement(Locators.accountInformation);
        Thread.sleep(2000);
    }

    public void clickAccountList() throws InterruptedException {
        clickElement(Locators.accountList);
        Thread.sleep(3000);
    }


    public void clickSearch(String data) throws InterruptedException {
        inputData(Locators.search, data);
        Thread.sleep(4000);
    }

    public void clickDetail() throws InterruptedException {
        clickElement(Locators.detail);
        Thread.sleep(4000);
    }

    public void clickClose() throws InterruptedException {
        clickElement(Locators.closeButton);
        Thread.sleep(4000);
    }


    public void clickStatement() throws InterruptedException {
        clickElement(Locators.Statement);
        Thread.sleep(4000);
    }

    public void scrollBottom(){
        scrollToBottom();
    }

    public void clickStatementButton() throws InterruptedException {
        clickElement(Locators.statementButton);
//        scrollToBottom(Locators.statementButton);
        Thread.sleep(6000);
    }

    public void openAccount() throws InterruptedException {
        clickElement(Locators.accountOpening);
        Thread.sleep(2000);
    }
    public void typeOfAccount() throws InterruptedException {
        clickElement(Locators.accountType);
        Thread.sleep(2000);
    }
    public void enterAccountType(String data) throws InterruptedException {
        inputData(Locators.accountTypeInput,data);
        pressEnter(Locators.accountTypeInput);
        Thread.sleep(2000);
    }

    public void clickTenure() throws InterruptedException {
        clickElement(Locators.tenure);
        Thread.sleep(2000);
    }
    public void enterTenure(String data) throws InterruptedException {
        inputData(Locators.tenureSize ,data);
        pressEnter(Locators.tenureSize);
        Thread.sleep(2000);

    }
    public void clickOpenAccount() throws InterruptedException {
        clickElement(Locators.linkAccount);
        Thread.sleep(2000);
    }
    public void enterOpenAccount(String data) throws InterruptedException {
        inputData(Locators.linkAccountInput,data);
        pressEnter(Locators.linkAccountInput);
        Thread.sleep(2000);
    }

    public void clickAmount() throws InterruptedException {
        clickElement(Locators.amount);
        Thread.sleep(2000);
    }

    public void selectAmountDropdown(String data) throws InterruptedException {
        selectByVisibleText(Locators.selectAmount, data);
        clickByMouse(Locators.selectAmount);
        Thread.sleep(2000);
    }

    public void clickAutoDebit()throws InterruptedException{
        clickElement(Locators.autoDebit);
        Thread.sleep(2000);
    }

    public void clickCondition() throws InterruptedException {
        clickElement(Locators.condition);
        Thread.sleep(2000);
    }

    public void clickSubmitButton() throws InterruptedException {
        clickElement(Locators.submitButton);
        Thread.sleep(3000);
    }
    public void clickConfirmButton() throws InterruptedException {
        clickElement(Locators.confirmButton);
        Thread.sleep(5000);
    }
}
