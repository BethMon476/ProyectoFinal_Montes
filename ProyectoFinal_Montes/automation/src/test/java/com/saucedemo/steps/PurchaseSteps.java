package com.saucedemo.steps;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.runner.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class PurchaseSteps {
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @When("usuario añade {string} al carrito")
    public void UsuarioAñadeProducto(String producto){
        inventoryPage = new InventoryPage(Hooks.driver);
        inventoryPage.AddProductToCart(producto);
    }

    @When("usuario hace click al carrito")
    public void UsuarioHaceClickAlCarrito(){
        inventoryPage = new InventoryPage(Hooks.driver);
        inventoryPage.GoToCart();
    }

    @When("usuario quita {string} del carrito")
    public void UsuarioQuitaProducto(String producto){
        cartPage = new CartPage(Hooks.driver);
        cartPage.RemoveProductFromCart(producto);
    }

    @When("usuario hace click a Checkout")
    public void UsuarioHaceClickCheckout(){
        cartPage = new CartPage(Hooks.driver);
        cartPage.GoToCheckout();
    }

    @When("usuario rellena el formulario con nombre {string} apellido {string} y código {string}")
    public void UsuarioRellenaFormulario(String firstName, String lastName, String postalCode){
        checkoutPage = new CheckoutPage(Hooks.driver);
        checkoutPage.EnterFirstName(firstName);
        checkoutPage.EnterLastName(lastName);
        checkoutPage.EnterPostalCode(postalCode);
    }

    @When("usuario hace click a Finish")
    public void UsuarioHaceClickFinish(){
        checkoutPage = new CheckoutPage(Hooks.driver);
        checkoutPage.Finish();
    }

    @When("usuario hace click a Back Home")
    public void UsuarioHaceClickHome(){
        checkoutPage = new CheckoutPage(Hooks.driver);
        checkoutPage.BackHome();
    }

    @When("usuario da click al menu")
    public void UsuarioAbreMenu(){
        inventoryPage.OpenMenu();
    }

    @And("hay {string} productos")
    public void ContarProductos(String cantidadEsperada){
        cartPage = new CartPage(Hooks.driver);
        int cantidadActual = cartPage.GetItemCount();
        Assert.assertEquals(
                String.valueOf(cantidadActual),
                cantidadEsperada,
                "⁉️La cantidad de productos no es la esperada"
        );
        System.out.println("   🪄Verificado: En el carrito hay " + cantidadActual + " productos");
    }

    @And("usuario hace click a Continue")
    public void UsuarioHaceClickContinue(){
        checkoutPage = new CheckoutPage(Hooks.driver);
        checkoutPage.Continue();
    }

    @And("usuario da click a logout")
    public void UsuarioHaceLogout(){
        inventoryPage.ClickLogout();
    }

    @Then("el contador del carrito dice {string}")
    public void LeerContadorDeCarrito(String cantidadEsperada){
        inventoryPage = new InventoryPage(Hooks.driver);
        int cantidadActual = inventoryPage.GetCartItemCount();
        Assert.assertEquals(
                String.valueOf(cantidadActual),
                cantidadEsperada,
                "⁉️La cantidad de productos no es la esperada"
        );
        System.out.println("   🪄Verificado: Carrito muestra " + cantidadActual + " productos");
    }

    @Then("usuario ve el Checkout")
    public void UsuarioAccedeAlCheckout(){
        checkoutPage = new CheckoutPage(Hooks.driver);
        checkoutPage.IsOnCheckoutPage();
        System.out.println("    🪄Verificado: Usuario está en el Checkout");
    }

    @Then("está en el carrito")
    public void UsuarioEnCarrito(){
        cartPage = new CartPage(Hooks.driver);
        cartPage.IsOnCartPage();
    }

    @Then("aparece el mensaje de confirmación")
    public void ApareceConfimacion(){
        checkoutPage = new CheckoutPage(Hooks.driver);
        checkoutPage.GetConfirmationMessage();
    }
}
