import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InventoryTest {

    WebDriver driver;
    LoginPage loginPage;
    InventoryPage inventoryPage;

    @BeforeEach
    void iniciar() {
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);

        // Login antes de cada test
        loginPage.login("standard_user", "secret_sauce");
    }

    // Añadir un producto al carrito
    @Test
    void anadirUnProductoAlCarrito() throws InterruptedException {
        inventoryPage.anadirBackpack();

        Thread.sleep(1000); // espera para que se actualice el carrito

        int numero = inventoryPage.obtenerNumeroCarrito();

        assertEquals(1, numero,
                "El carrito deberia tener 1 producto");
    }

    // Añadir dos productos al carrito
    @Test
    void anadirDosProductosAlCarrito() throws InterruptedException {
        inventoryPage.anadirBackpack();
        inventoryPage.anadirBikeLight();

        Thread.sleep(1000); // espera para que se actualice el carrito

        int numero = inventoryPage.obtenerNumeroCarrito();

        assertEquals(2, numero,
                "El carrito deberia tener 2 productos");
    }

    // Botón cambia tras añadir producto
    @Test
    void botonCambiaTrasAnadirProducto() throws InterruptedException {
        inventoryPage.anadirBackpack();

        Thread.sleep(1000); // espera para que cambie el botón

        assertTrue(inventoryPage.botonRemoveVisible(),
                "El boton deberia cambiar a 'Remove'");
    }

    @AfterEach
    void cerrar() {
        if (driver != null) {
            driver.quit();
        }
    }
}