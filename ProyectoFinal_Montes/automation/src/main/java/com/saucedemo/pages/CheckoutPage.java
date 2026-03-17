package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private By firstNameTxtBox = By.cssSelector("[data-test='firstName']");
    private By lastNameTxtBox = By.cssSelector("[data-test='lastName']");
    private By postalCodeTxtBox = By.cssSelector("[data-test='postalCode']");
    private By continueBtn = By.id("continue");

    private By finishBtn = By.id("finish");
    private By confirmationMsg = By.className("complete-header");
    private By backHomeBtn = By.id("back-to-products");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean IsOnCheckoutPage(){
        return IsElementDisplayed(firstNameTxtBox);
    }

    public void EnterFirstName(String firstName) {
        WaitForVisibility(firstNameTxtBox);
        WaitAndType(firstNameTxtBox, firstName);
    }

    public void EnterLastName(String lastName) {
        WaitForVisibility(lastNameTxtBox);
        WaitAndType(lastNameTxtBox, lastName);
    }

    public void EnterPostalCode(String postalCode) {
        WaitForVisibility(postalCodeTxtBox);
        WaitAndType(postalCodeTxtBox, postalCode);
    }

    public CheckoutPage Continue() {
        WaitAndClick(continueBtn);
        return this;
    }

    public CheckoutPage Finish() {
        WaitAndClick(finishBtn);
        return this;
    }

    public String GetConfirmationMessage() {
        return WaitAndGetText(confirmationMsg);
    }

    public InventoryPage BackHome() {
        WaitAndClick(backHomeBtn);
        return new InventoryPage(driver);
    }
}
