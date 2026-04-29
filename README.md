# 🚗 JavaCar — Sistema de Gestió de Lloguer de Vehicles

Un sistema de gestió de lloguer de vehicles implementat completament en **Java** com a projecte de Programació Orientada a Objectes (POO).

---

## 📦 Contingut del Projecte

El projecte conté la implementació completa del sistema JavaCar en Java, incloent:

- Jerarquia de classes de vehicles: `Cotxe`, `Moto` i `Furgoneta` amb herència i polimorfisme
- Interfície `Llogable` per garantir el càlcul del preu de lloguer en tots els vehicles
- Classe abstracta `Vehicle` com a base comuna per a tots els vehicles
- Classes auxiliars `Motor` i `Roda` per representar els components del vehicle
- Classe estàtica `GestorLloguers` per gestionar operacions sobre col·leccions de vehicles
- Càlcul automàtic de l'etiqueta mediambiental de la DGT per a cada vehicle
- Testos unitaris i validació contínua amb GitHub Actions (CI/CD)

---

## ⚙️ Funcionalitats Principals

- **Gestió de vehicles**: Registre de cotxes, motos i furgonetes amb les seves característiques específiques
- **Càlcul de preus personalitzat**: Cada tipus de vehicle aplica la seva pròpia lògica de preu (ex: moto amb cilindrada > 500 cc suma 5 €/dia; furgoneta amb càrrega > 1000 kg suma 10 €/dia)
- **Càlcul d'ingressos totals**: Obté el total de guanys de tots els vehicles per un nombre determinat de dies
- **Filtratge per preu**: Selecciona els vehicles que no superen un preu màxim per dia
- **Etiqueta ambiental DGT**: Assigna i recalcula automàticament el distintiu ambiental de cada vehicle segons la normativa vigent
- **Validació automàtica**: Cada `push` a `main` executa els testos unitaris via GitHub Actions

---

## 🛠️ Stack Tecnològic

| Tecnologia / Concepte | Ús |
|---|---|
| Java | Llenguatge principal del projecte |
| POO (classes i herència) | `Vehicle`, `Cotxe`, `Moto`, `Furgoneta` hereten i especialitzen comportament |
| Interfícies | `Llogable` garanteix `calcularPreu(dies)` en tots els vehicles |
| Classes abstractes | `Vehicle` defineix l'estructura base sense poder instanciar-se |
| Arrays (`Roda[]`) | Emmagatzematge de les rodes de cada vehicle |
| Mètodes estàtics | `GestorLloguers` opera sobre llistes sense necessitat d'instàncies |
| JUnit | Testos unitaris per validar el comportament de cada classe |
| GitHub Actions | Pipeline de CI/CD que executa els testos automàticament |

---

## 🚘 Tipus de Vehicles

### `Cotxe`
Vehicle estàndard amb nombre de places com a atribut extra. El preu de lloguer es calcula directament a partir del `preuBase` per dia.

### `Moto`
Vehicle de dos rodes amb cilindrada (en cc) com a atribut extra. Si la cilindrada supera els **500 cc**, s'afegeixen **5 €** al preu base diari.

### `Furgoneta`
Vehicle de càrrega amb capacitat de càrrega (en kg) com a atribut extra. Si la capacitat supera els **1000 kg**, s'afegeixen **10 €** al preu base diari.

---

## 🌱 Distintiu Ambiental DGT

Tots els vehicles compten amb una etiqueta mediambiental assignada automàticament al constructor, seguint la normativa oficial de la DGT. L'etiqueta es recalcula si les característiques del vehicle canvien. Les categories possibles són: **Zero**, **ECO**, **C** i **B**.

Consulta el criteri oficial aquí:
🔗 [Distintiu Ambiental de la DGT – Ajuntament de Barcelona](https://ajuntament.barcelona.cat/qualitataire/ca/zona-de-baixes-emissions/el-distintiu-ambiental-de-la-dgt)

---

## 🏗️ Arquitectura del Projecte

```
src/
├── Llogable.java            ← Interfície amb calcularPreu(dies)
├── Vehicle.java             ← Classe abstracta base
├── Cotxe.java               ← Vehicle amb nombrePlaces
├── Moto.java                ← Vehicle amb cilindrada
├── Furgoneta.java           ← Vehicle amb capacitatCarga
├── Motor.java               ← Component: tipus i potència
├── Roda.java                ← Component: marca i diàmetre
└── GestorLloguers.java      ← Operacions estàtiques sobre llistes
```

---

## 🚀 Com Executar

```bash
# Compilar
javac src/*.java

# Executar
java Main

# Executar testos
mvn test
```

---

## 📐 Documentació UML

El projecte inclou documentació tècnica completa:

- **Diagrama de classes** — jerarquia de vehicles, interfícies i relacions
- **Diagrama de casos d'ús** — mínim 3 casos directes + 3 d'indirectes
- **Taula de requisits funcionals** — sobre un mínim de 3 casos d'ús
- **Diagrames d'activitat** — sobre un mínim de 3 casos d'ús

---

## ✅ Testos i CI/CD

El projecte inclou **testos unitaris** per a cada classe i funcionalitat. La validació és automàtica: cada `push` a la branca `main` executa el pipeline de **GitHub Actions**, garantint que el codi sempre funciona correctament.

---

## 👤 Autor

Desenvolupat com a projecte de pràctica de Programació Orientada a Objectes en Java.

> Pràctica PR02 — Mòduls: 0485-Programació · 0487-Entorns · 1708-Sostenibilitat
