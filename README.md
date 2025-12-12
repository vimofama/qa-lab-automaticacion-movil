# 🛒 Automatización Móvil - My Demo App (SauceLabs)

## 📋 Descripción del Proyecto

Proyecto de **automatización de pruebas móviles** para Android utilizando **Java + Maven + Appium + Cucumber** con patrón **Page Object Model (POM)**.

Este proyecto fue desarrollado para automatizar las pruebas de regresión de la aplicación móvil de una tienda en línea, con el objetivo de identificar y detectar comportamientos no deseados antes de pasar al equipo de QA.

## 🎯 Objetivo

Validar la funcionalidad del **carrito de compras** de la aplicación My Demo App, ejecutando 3 casos de prueba configurados con diferentes productos y cantidades. Las pruebas automatizadas se ejecutan cada vez que el equipo de desarrollo entrega un nuevo APK.

## 🏗️ Arquitectura del Proyecto

```
ejemplo_clase/
├── src/
│   ├── main/java/com/ct/mobile/
│   │   └── config/                      # Configuración del framework
│   │       ├── Config.java              # Lectura de propiedades
│   │       ├── DesiredCapsFactory.java  # Capabilities de Appium
│   │       └── MobileDriverManager.java # Gestión del driver
│   │
│   └── test/
│       ├── java/com/ct/mobile/
│       │   ├── glue/                    # Step Definitions
│       │   │   ├── MyDemoAppStepsDef.java
│       │   │   └── HomeStepDef.java
│       │   ├── hooks/                   # Hooks de Cucumber
│       │   │   └── Hook.java
│       │   ├── runner/                  # Test Runner
│       │   │   └── cucumberRunner.java
│       │   ├── step/                    # Lógica de pasos (Actions)
│       │   │   ├── CartSteps.java
│       │   │   ├── HomeStep.java
│       │   │   ├── MainSteps.java
│       │   │   └── ProductSteps.java
│       │   └── view/                    # Page Objects (Locators)
│       │       ├── CartView.java
│       │       ├── DetailsAPKView.java
│       │       ├── HomeView.java
│       │       ├── MainView.java
│       │       └── ProductView.java
│       │
│       └── resources/
│           ├── app/android/             # APKs de prueba
│           │   ├── apkinfo.apk
│           │   └── mda-2.0.2-23.apk
│           ├── config/
│           │   └── android.properties   # Configuración Android
│           └── features/                # Archivos Gherkin
│               ├── MyDemoApp.feature
│               └── simple.feature
│
├── target/
│   └── cucumber-reports.html           # Reporte de ejecución
└── pom.xml                             # Dependencias Maven
```

## 🔧 Tecnologías Utilizadas

- **Java 17+**
- **Maven 3.9+**
- **Appium** (cliente Java)
- **Cucumber 7.x** (BDD)
- **Selenium WebDriver**
- **JUnit 5**
- **AssertJ** (assertions)

## 🚀 Ejecución de Pruebas

### Ejecutar todas las pruebas
```bash
mvn clean test
```

### Ejecutar con tags específicos
```bash
mvn clean test -Dcucumber.filter.tags="@test"
```

### Ver reporte
Después de la ejecución, abrir:
```
target/cucumber-reports.html
```
