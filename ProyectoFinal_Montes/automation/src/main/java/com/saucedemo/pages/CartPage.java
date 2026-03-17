package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {
    private By removeBackpackBtn = By.id("remove-sauce-labs-backpack");
    private By removeBikeLightBtn = By.id("remove-sauce-labs-bike-light");
    private By removeBoltTshirtBtn = By.id("remove-sauce-labs-bolt-t-shirt");
    private By removeFleeceJacketBtn = By.id("remove-sauce-labs-fleece-jacket");
    private By removeOnesieBtn = By.id("remove-sauce-labs-onesie");
    private By removeRedTShirtBtn = By.id("remove-test.allthethings()-t-shirt-(red)");

    private By itemName = By.className("inventory_item_name");

    private By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver){
        super(driver);
    }

    public boolean IsOnCartPage(){
        return IsElementDisplayed(checkoutBtn);
    }

    public int GetItemCount(){
        List<WebElement> items = driver.findElements(itemName);
        return items.size();
    }

    public void RemoveProductFromCart(String productName) {
        switch (productName) {
            case "Sauce Labs Backpack":
                WaitAndClick(removeBackpackBtn);
                break;
            case "Sauce Labs Bike Light":
                WaitAndClick(removeBikeLightBtn);
                break;
            case "Sauce Labs Bolt T-Shirt":
                WaitAndClick(removeBoltTshirtBtn);
                break;
            case "Sauce Labs Fleece Jacket":
                WaitAndClick(removeFleeceJacketBtn);
                break;
            case "Sauce Labs Onesie":
                WaitAndClick(removeOnesieBtn);
                break;
            case "Red T-Shirt":
                WaitAndClick(removeRedTShirtBtn);
                break;
            default:
                throw new IllegalArgumentException("⁉️Producto no reconocido: " + productName);
        }
    }

    public CheckoutPage GoToCheckout(){
        WaitAndClick(checkoutBtn);
        return new CheckoutPage(driver);
    }
}
