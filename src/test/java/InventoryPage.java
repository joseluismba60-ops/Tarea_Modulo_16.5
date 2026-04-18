import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InventoryPage {

    WebDriver driver;
    WebDriverWait wait;

    // Productos (botones)
    private By backpackBtn = By.id("add-to-cart-sauce-labs-backpack");
    private By bikeLightBtn = By.id("add-to-cart-sauce-labs-bike-light");

    // Botón que cambia a "Remove"
    private By removeBackpackBtn = By.id("remove-sauce-labs-backpack");

    // Carrito
    private By carritoBadge = By.className("shopping_cart_badge");

    // Constructor
    public InventoryPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    // Añadir Backpack
    public void anadirBackpack(){
        wait.until(ExpectedConditions.elementToBeClickable(backpackBtn)).click();
    }

    // Añadir Bike Light
    public void anadirBikeLight() {
        driver.findElement(bikeLightBtn).click();
    }

    // Obtener número de productos en carrito (seguro)
    public int obtenerNumeroCarrito(){
        if (driver.findElements(carritoBadge).isEmpty()) {
            return 0;
        }
        return Integer.parseInt(driver.findElement(carritoBadge).getText());
    }

    // Verificar si botón Remove aparece
    public boolean botonRemoveVisible(){
        return driver.findElements(removeBackpackBtn).size() > 0;
    }
}