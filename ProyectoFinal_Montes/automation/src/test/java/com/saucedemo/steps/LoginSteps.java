package com.saucedemo.steps;

import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.runner.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @Given("usuario está en el login de SauceDemo")
    public void UsuarioEnLaPaginaDeLogin(){
        loginPage = new LoginPage(Hooks.driver);
        loginPage.GoTo();
        System.out.println("Navegar al login");
    }

    @Given("el usuario está logueado como {string}")
    public void UsuarioLogueadoComo(String usuario){
        loginPage = new LoginPage(Hooks.driver);
        loginPage.GoTo();
        inventoryPage = loginPage.LogInAs(usuario, "secret_sauce");
    }

    @When("usuario ingresa username {string}")
    public void UsuarioIngresaUsername(String username){
        loginPage = new LoginPage(Hooks.driver);
        loginPage.EnterUsername(username);
    }

    @And("usuario ingresa pass {string}")
    public void UsuarioIngresaPass(String pass){
        loginPage = new LoginPage(Hooks.driver);
        loginPage.EnterPassword(pass);
    }

    @And("usuario hace click en login")
    public void UsuarioHaceClickEnLogin(){
        loginPage = new LoginPage(Hooks.driver);
        loginPage.ClickLogin();
    }

    @And("el título es {string}")
    public void RevisarTituloDespuesDeLogin(String expTitle){
        inventoryPage = new InventoryPage(Hooks.driver);
        inventoryPage.GetPageTitle();
        String currentTitle = inventoryPage.GetPageTitle();
        Assert.assertEquals(currentTitle, expTitle, "⁉️El título no coincide");
        System.out.println("    🪄Verificado: El título es: '" + currentTitle + "'");
    }

    @Then("usuario accede a la página de inventario")
    public void UsuarioAccedeAInventario() {
        inventoryPage = new InventoryPage(Hooks.driver);
        Assert.assertTrue(
                inventoryPage.IsOnInventoryPage(),
                "⁉️Usuario deberia estar en la página de inventario"
        );
        System.out.println("    🪄Verificado: Estamos en la página de inventario");
    }

    @Then("usuario regresa al login de SauceDemo")
    public void UsuarioRegresaAPaginaDeLogin() {
        loginPage = new LoginPage(Hooks.driver);
        Assert.assertTrue(
                loginPage.IsLoginBtnDisplayed(),
                "Usuario debería estar en la página de login"
        );
        System.out.println("    🪄Verificado: Regresamos a la página de login");
    }
}
