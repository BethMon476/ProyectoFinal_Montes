package com.saucedemo.runner;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class Hooks {
    public static WebDriver driver;

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("Iniciando: "+ scenario.getName());

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        options.addArguments("--disable-search-engine-choice-screen", "--disable-notifications", "--disable-infobars", "--remote-allow-origins=*");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile_password_manager_enabled", false);
        prefs.put("profile_password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
    }

    @After
    public void tearDown(Scenario scenario){
        if (scenario.isFailed()){
            System.out.println("\n⁉️ Falló: " + scenario.getName());
        } else {
            System.out.println("\n⭐ Pasó: " + scenario.getName());
        }


        if (driver != null) {
            driver.quit();
        }
    }
}
