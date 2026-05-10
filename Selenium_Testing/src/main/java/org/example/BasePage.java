package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import javax.lang.model.element.Element;
import javax.swing.*;
import java.awt.event.ActionEvent;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getElement(By locator) {
        return driver.findElement(locator);
    }

    public void inputData(By locator, String data) {
        getElement(locator).sendKeys(data);
    }

    public void clickElement(By locator) {
        getElement(locator).click();
    }

    public void pressEnter(By locator){
        WebElement element = getElement(locator);
        element.sendKeys(Keys.ENTER);
    }

    public void scrollToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    public void selectByVisibleText(By locator,String data){
        WebElement dropdownElement = getElement(locator);
        Select select =  new Select(dropdownElement);
        select.selectByVisibleText(data);
//        select.selectByValue(data);
//        dropdownElement.sendKeys(Keys.ENTER);
    }

    public void clickByMouse(By locator) {
        WebElement element = getElement(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).click().perform();
    }


}
