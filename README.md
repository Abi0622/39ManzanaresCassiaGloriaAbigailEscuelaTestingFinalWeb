## Automatización Web – SauceDemo

**Descripción General**

Este proyecto contiene la automatización de pruebas funcionales del sitio web SauceDemo utilizando:

- Selenium WebDriver

- Serenity BDD

- Cucumber (Gherkin)

- JUnit

- Maven

La automatización cubre los principales módulos del flujo de compra del sistema bajo un enfoque E2E (End-to-End).

Las pruebas están organizadas bajo:

 - Happy Path (flujos exitosos)
 - Unhappy Path (validaciones negativas y control de errores)

**¿Qué hace la automatización?**

La suite valida el flujo completo de compra:

Login → Inventario → Carrito → Checkout Información → Checkout Resumen

**Tecnologías Utilizadas**

- Java 
- Maven 
- Selenium WebDriver 
- Serenity BDD 
- Cucumber 
- JUnit

**Reportes**

Serenity genera automáticamente reportes HTML en:

    target/site/serenity/index.html