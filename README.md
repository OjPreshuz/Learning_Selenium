# Selenium Automation Examples

Small Selenium WebDriver examples built with Java and Maven.

## Requirements

- Java 11 or newer
- Maven 3.8 or newer
- Chrome, Firefox, or Edge for the browser demos

## Project layout

```text
src/
  main/java/com/example1/
    SeleniumProject.java
    selenium/
      EbayAutomationDemo.java
      LocatorDemo.java
      SauceDemoLogin.java
      WebDriverBasicsDemo.java
  test/java/com/example1/
    SeleniumProjectTest.java
```

## Verify the project

```bash
mvn test
```

## Run a browser demo

Compile first, then run one class from the project root:

```bash
mvn compile
java -cp "target/classes;target/dependency/*" com.example1.selenium.SauceDemoLogin
```

The demos use WebDriverManager to resolve browser drivers. Update the browser or example URL in the class before running a different browser workflow.
