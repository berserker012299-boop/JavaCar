# 🚗 JavaCar — Sistema de Gestión de Alquiler de Vehículos

Un sistema de gestión de alquiler de vehículos implementado completamente en **Java** como proyecto de Programación Orientada a Objetos (POO).

---

## 📦 Contenido del Proyecto

El proyecto contiene la implementación completa del sistema JavaCar en Java, incluyendo:

- Jerarquía de clases de vehículos: `Coche`, `Moto` y `Furgoneta` con herencia y polimorfismo
- Interfaz `Alquilable` para garantizar el cálculo del precio de alquiler en todos los vehículos
- Clase abstracta `Vehiculo` como base común para todos los vehículos
- Clases auxiliares `Motor` y `Rueda` para representar los componentes del vehículo
- Clase estática `GestorAlquileres` para gestionar operaciones sobre colecciones de vehículos
- Cálculo automático de la etiqueta medioambiental de la DGT para cada vehículo
- Tests unitarios y validación continua con GitHub Actions (CI/CD)

---

## ⚙️ Funcionalidades Principales

- **Gestión de vehículos**: Registro de coches, motos y furgonetas con sus características específicas
- **Cálculo de precios personalizado**: Cada tipo de vehículo aplica su propia lógica de precio (ej: moto con cilindrada > 500 cc suma 5 €/día; furgoneta con carga > 1000 kg suma 10 €/día)
- **Cálculo de ingresos totales**: Obtiene el total de ganancias de todos los vehículos por un número determinado de días
- **Filtrado por precio**: Selecciona los vehículos que no superan un precio máximo por día
- **Etiqueta ambiental DGT**: Asigna y recalcula automáticamente el distintivo ambiental de cada vehículo según la normativa vigente
- **Validación automática**: Cada `push` a `main` ejecuta los tests unitarios vía GitHub Actions

---

## 🛠️ Stack Tecnológico

| Tecnología / Concepto | Uso |
|---|---|
| Java | Lenguaje principal del proyecto |
| POO (clases y herencia) | `Vehiculo`, `Coche`, `Moto`, `Furgoneta` heredan y especializan comportamiento |
| Interfaces | `Alquilable` garantiza `calcularPrecio(dias)` en todos los vehículos |
| Clases abstractas | `Vehiculo` define la estructura base sin poder instanciarse |
| Arrays (`Rueda[]`) | Almacenamiento de las ruedas de cada vehículo |
| Métodos estáticos | `GestorAlquileres` opera sobre listas sin necesidad de instancias |
| JUnit | Tests unitarios para validar el comportamiento de cada clase |
| GitHub Actions | Pipeline de CI/CD que ejecuta los tests automáticamente |

---

## 🚘 Tipos de Vehículos

### `Coche`
Vehículo estándar con número de plazas como atributo extra. El precio de alquiler se calcula directamente a partir del `precioBase` por día.

### `Moto`
Vehículo de dos ruedas con cilindrada (en cc) como atributo extra. Si la cilindrada supera los **500 cc**, se añaden **5 €** al precio base diario.

### `Furgoneta`
Vehículo de carga con capacidad de carga (en kg) como atributo extra. Si la capacidad supera los **1000 kg**, se añaden **10 €** al precio base diario.

---

## 🌱 Distintivo Ambiental DGT

Todos los vehículos cuentan con una etiqueta medioambiental asignada automáticamente en el constructor, siguiendo la normativa oficial de la DGT. La etiqueta se recalcula si las características del vehículo cambian. Las categorías posibles son: **Zero**, **ECO**, **C** y **B**.

Consulta el criterio oficial aquí:
🔗 [Distintivo Ambiental de la DGT – Ayuntamiento de Barcelona](https://ajuntament.barcelona.cat/qualitataire/ca/zona-de-baixes-emissions/el-distintiu-ambiental-de-la-dgt)

---

## 🏗️ Arquitectura del Proyecto

```
src/
├── Alquilable.java          ← Interfaz con calcularPrecio(dias)
├── Vehiculo.java            ← Clase abstracta base
├── Coche.java               ← Vehículo con numeroPlazas
├── Moto.java                ← Vehículo con cilindrada
├── Furgoneta.java           ← Vehículo con capacidadCarga
├── Motor.java               ← Componente: tipo y potencia
├── Rueda.java               ← Componente: marca y diámetro
└── GestorAlquileres.java    ← Operaciones estáticas sobre listas
```

---

## 🚀 Cómo Ejecutar

```bash
# Compilar
javac src/*.java

# Ejecutar
java Main

# Ejecutar tests
mvn test
```

---

## 📐 Documentación UML

El proyecto incluye documentación técnica completa:

- **Diagrama de clases** — jerarquía de vehículos, interfaces y relaciones
- **Diagrama de casos de uso** — mínimo 3 casos directos + 3 indirectos
- **Tabla de requisitos funcionales** — sobre un mínimo de 3 casos de uso
- **Diagramas de actividad** — sobre un mínimo de 3 casos de uso

---

## ✅ Tests y CI/CD

El proyecto incluye **tests unitarios** para cada clase y funcionalidad. La validación es automática: cada `push` a la rama `main` ejecuta el pipeline de **GitHub Actions**, garantizando que el código siempre funciona correctamente.

---

## 👤 Autor

Desarrollado como proyecto de práctica de Programación Orientada a Objetos en Java.

> Práctica PR02 — Módulos: 0485-Programación · 0487-Entornos · 1708-Sostenibilidad
