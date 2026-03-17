package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {
    private By pageTitle = By.className("title");

    private By addBackpackBtn = By.id("add-to-cart-sauce-labs-backpack");
    private By addBikeLightBtn = By.id("add-to-cart-sauce-labs-bike-light");
    private By addBoltTshirtBtn = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private By addFleeceJacketBtn = By.id("add-to-cart-sauce-labs-fleece-jacket");
    private By addOnesieBtn = By.id("add-to-cart-sauce-labs-onesie");
    private By addRedTShirtBtn = By.id("add-to-cart-test.allthethings()-t-shirt-(red)");

    private By cartBtn = By.className("shopping_cart_link");
    private By cartItemNumber = By.className("shopping_cart_badge");
    private By burgerMenuBtn = By.id("react-burger-menu-btn");
    private By logoutBtn = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean IsOnInventoryPage(){
        return GetCurrentUrl().contains("inventory");
    }

    public String GetPageTitle(){
        return WaitAndGetText(pageTitle);
    }

    public InventoryPage AddProductToCart(String productName) {
        switch (productName) {
            case "Sauce Labs Backpack":
                WaitAndClick(addBackpackBtn);
                break;
            case "Sauce Labs Bike Light":
                WaitAndClick(addBikeLightBtn);
                break;
            case "Sauce Labs Bolt T-Shirt":
                WaitAndClick(addBoltTshirtBtn);
                break;
            case "Sauce Labs Fleece Jacket":
                WaitAndClick(addFleeceJacketBtn);
                break;
            case "Sauce Labs Onesie":
                WaitAndClick(addOnesieBtn);
                break;
            case "Red T-Shirt":
                WaitAndClick(addRedTShirtBtn);
                break;
            default:
                throw new IllegalArgumentException("⁉️Producto no reconocido: " + productName);
        }
        return this;
    }

    public int GetCartItemCount() {
        try {
            String badgeText = WaitAndGetText(cartItemNumber);
            return Integer.parseInt(badgeText);
        } catch (Exception e) {
            return 0;
        }
    }

    public CartPage GoToCart(){
        WaitAndClick(cartBtn);
        return new CartPage(driver);
    }

    public void OpenMenu(){
        WaitAndClick(burgerMenuBtn);
    }
    public LoginPage ClickLogout(){
        WaitAndClick(logoutBtn);
        return new LoginPage(driver);
    }
}
