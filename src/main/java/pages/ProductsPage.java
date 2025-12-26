package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


public class ProductsPage {
    private WebDriver driver;

    //Locators
    private By productProductName = By.className("inventory_details_name");
    private By productProductPrice = By.className("inventory_details_price");
    private By backToProductButton = By.id("back-to-products");

    public ProductsPage(WebDriver webDriver) {
        driver = webDriver;
    }

    public void verifyProductNameAndProductPrice(String ProductName, String ProductPrice) {
        Assert.assertEquals(driver.findElement(productProductName).getText(), ProductName, "Product Name matched!");
        Assert.assertEquals(driver.findElement(productProductPrice).getText(), ProductPrice, "Product Price matched!");
    }

    public void clickBackToProductsButton(){
        driver.findElement(backToProductButton).click();
    }
}
