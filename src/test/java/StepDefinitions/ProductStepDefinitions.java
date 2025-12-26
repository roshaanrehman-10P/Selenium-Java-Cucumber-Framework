package StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import pages.ProductsPage;
import utility.BrowserManager;

public class ProductStepDefinitions {

    private ProductsPage productsPage;

    @Given("I am on product page")
    public void iAmOnProductPage() {
        productsPage = new ProductsPage(BrowserManager.getDriver());
    }

    @And("I verify the Product Name {string} and Product Prices {string}")
    public void iVerifyTheProductNameAndProductPrices(String ProductName, String ProductPrice) {
        productsPage.verifyProductNameAndProductPrice(ProductName, ProductPrice);
    }

    @And("I click on back to products button")
    public void iClickOnBackToProductsButton() {
        productsPage.clickBackToProductsButton();
    }
}
