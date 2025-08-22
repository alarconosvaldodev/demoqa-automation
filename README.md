# Proyecto de Automatización con Selenium, POM, JUnit y Cucumber

## Descripción
Este proyecto automatiza casos de prueba sobre el portal [DemoQA](https://demoqa.com), utilizando el patrón **Page Object Model (POM)**, **Maven** como gestor de dependencias y **JUnit + Cucumber** para la ejecución de escenarios.

Se desarrollaron dos casos de prueba principales:
- **Caso 1:** Gestión de usuario, agregar y eliminar libros en el módulo *Book Store Application*, y validación de login inválido tras eliminar la cuenta.
- **Caso 2:** Creación de usuario, validación en *Nested Frames*, diligenciamiento de *Practice Form*, eliminación de la cuenta y validación de login inválido.

---
## Ejecución
La ejecución y reportes se pueden generar si se tiene instalado maven, en la carpeta donde está descargado el proyecto se ejecuta:
- **Caso 1:* mvn -Dtest=ValidateFormRunner test
- **Caso 2:* mvn -Dtest=ValidateBookStoreRunner test
- Ambos: mvn -Dtest=ValidateFormRunner,ValidateBookRunner test

- Posteriormente se puede encontrar en la carpeta el archivo: target/cucumber-report1.html y target/cucumber-report2.html, el cuál se abre en un navegador
## Tecnologías utilizadas
- Java 11+
- Selenium 4
- Cucumber JVM + JUnit
- Maven 3.6+
- WebDriverManager
- Lombok

---