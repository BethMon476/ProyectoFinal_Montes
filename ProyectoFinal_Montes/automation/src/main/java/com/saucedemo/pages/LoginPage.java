package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private By usernameTxtBox = By.id("user-name");
    private By passwordTxtBox = By.id("password");
    private By loginBtn = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");

    private static final String URL = "https://www.saucedemo.com";

    public LoginPage(WebDriver driver) {
        super(driver);
    }


    public LoginPage GoTo() {
        driver.get(URL);
        return this;
    }

    public boolean IsUsernameTxtBoxDisplayed(){
        return IsElementDisplayed(usernameTxtBox);
    }

    public boolean IsPasswordTxtBoxDisplayed(){
        return IsElementDisplayed(passwordTxtBox);
    }

    public boolean IsLoginBtnDisplayed(){
        return IsElementDisplayed(loginBtn);
    }

    public LoginPage EnterUsername(String username){
        WaitAndType(usernameTxtBox, username);
        return this;
    }

    public LoginPage EnterPassword(String pass){
        WaitAndType(passwordTxtBox, pass);
        return this;
    }

    public InventoryPage ClickLogin(){
        WaitAndClick(loginBtn);
        return new InventoryPage(driver);
    }

    public LoginPage ClickLoginExpectingError(){
        WaitAndClick(loginBtn);
        return this;
    }

    public InventoryPage LogInAs(String username, String pass){
        EnterUsername(username);
        EnterPassword(pass);
        return ClickLogin();
    }

    public LoginPage AttemptLogin(String username, String pass){
        EnterUsername(username);
        EnterPassword(pass);
        return ClickLoginExpectingError();
    }

    public boolean IsErrorDisplayed(){
        return IsElementDisplayed(errorMessage);
    }

    public String GetErrorMessage(){
        return WaitAndGetText(errorMessage);
    }

    public boolean IsOnLoginPage()
    {
        return IsElementDisplayed(loginBtn);
    }
}
