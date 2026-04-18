import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {
    WebDriver driver;
    LoginPage loginPage;

    @BeforeEach
    void iniciar(){
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @Test
    void loginCorrecto(){
        loginPage.login("standard_user", "secret_sauce");

        String urlActual = loginPage.obtenerUrlActual();

        assertTrue(urlActual.contains("inventory"),
                "El usuario deberia entrar a inventario tras login correcto");
    }

    @Test
    void loginIncorrecto(){
        loginPage.login("standard_user", "clave_incorrrecta");

        assertTrue(loginPage.errorVisible(),
                "Deberia mostrarse un mensaje de error");

        assertTrue(loginPage.obtenerTextoError()
                .contains("Username and password do not match"),
                "El mensaje de error es el esperado");
    }

    @AfterEach
    void cerrar(){
        if (driver != null){
            driver.quit();
        }
    }
}
