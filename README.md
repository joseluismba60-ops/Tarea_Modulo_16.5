Este proyecto tiene como finalidad la automatización de pruebas funcionales sobre la aplicación web
de demostración SauceDemo, utilizando Selenium WebDriver junto con el framework de pruebas JUnit 5. 
El objetivo principal es validar el correcto funcionamiento de las principales funcionalidades del 
sistema, simulando el comportamiento de un usuario real.

## Pruebas automatizadas (Tests)
Las pruebas automatizadas implementadas en este proyecto están desarrolladas utilizando JUnit 5. 
Estas pruebas tienen como finalidad verificar el correcto comportamiento de las funcionalidades 
principales de la aplicación.

Cada test representa un escenario concreto de uso, como el inicio de sesión, la adición de productos 
al carrito o la validación de cambios en la interfaz de usuario. Para asegurar la correcta ejecución 
de estos escenarios, se utilizan aserciones que permiten comparar los resultados obtenidos con los resultados 
esperados.

## LoginTest
<img width="1366" height="725" alt="imagen" src="https://github.com/user-attachments/assets/90cdab90-ad53-4f3b-859b-496f47aee0c5" />
<img width="1366" height="727" alt="imagen" src="https://github.com/user-attachments/assets/85babbee-9e4c-4902-89e0-f33795d53183" />
<img width="1366" height="729" alt="imagen" src="https://github.com/user-attachments/assets/69d37706-d9d8-468f-8101-9b96372dff60" />


## InventoryTest
<img width="1366" height="729" alt="imagen" src="https://github.com/user-attachments/assets/7d7a3d54-a829-4447-88a5-594e29904633" />
<img width="1366" height="730" alt="imagen" src="https://github.com/user-attachments/assets/986825e9-f403-4c01-ab7e-41830d5473fc" />
<img width="1366" height="729" alt="imagen" src="https://github.com/user-attachments/assets/6c9d1598-1e25-4d6b-94f2-41b4d778364f" />
<img width="1366" height="730" alt="imagen" src="https://github.com/user-attachments/assets/22587b63-01fc-4eac-bc9f-f4241b882e42" />

## Paginas (Page Object Model)
El proyecto está estructurado siguiendo el patrón de diseño Page Object Model (POM), el cual permite separar 
la lógica de los tests de la interacción con la interfaz de usuario.

Cada clase de tipo página representa una pantalla de la aplicación y contiene los localizadores de los 
elementos web, así como los métodos necesarios para interactuar con ellos. En este proyecto se han 
implementado principalmente las clases LoginPage e InventoryPage.
