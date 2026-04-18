import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    // Localizadores
    private By campoUsuario = By.id("user-name");
    private By campoPassword = By.id("password");
    private By botonLogin = By.id("login-button");
    private By mensajeError = By.cssSelector("h3[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    // Escribir usuario
    public void escribirUsuario(String usuario){
        driver.findElement(campoUsuario).clear();
        driver.findElement(campoUsuario).sendKeys(usuario);
    }

    // Escribir contraseña
    public void escribirPassword(String password){
        driver.findElement(campoPassword).clear();
        driver.findElement(campoPassword).sendKeys(password);
    }

    // Pulsar boton login
    public void pulsarLogin(){
        driver.findElement(botonLogin).click();
    }

    // Login completo
    public void login(String usuario, String password){
        escribirUsuario(usuario);
        escribirPassword(password);
        pulsarLogin();
    }

    // Obtener URL actual
    public String obtenerUrlActual(){
        return driver.getCurrentUrl();
    }

    // Verificar si hay error
    public boolean errorVisible() {
        return driver.findElements(mensajeError).size() > 0;
    }

    // Obtener texto error
    public String obtenerTextoError(){
        return driver.findElement(mensajeError).getText();
    }
}

