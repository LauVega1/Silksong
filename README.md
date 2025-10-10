Podrias modificar mi readm.me con los cambios?
# Silksong: Sistema de Combate con Patrones de Diseño

## 🎮 Descripción del Proyecto

**Silksong** es una implementación educativa de un sistema de combate inspirado en metroidvanias, donde demostramos la aplicación práctica de patrones de diseño en Java. Sigue las aventuras de Hornet, quien despierta en un reino en ruinas y debe enfrentarse a criaturas corruptas utilizando reliquias y objetos misteriosos.

Este proyecto implementa mecánicas de juego flexibles y extensibles mediante tres patrones de diseño fundamentales.

## 🏗️ Arquitectura y Patrones Implementados

### 📁 Estructura del Proyecto
```
src/
├── app/App.java                # Punto de entrada principal
├── entidades/                  # Entidades del juego
│   ├── Hornet.java             # Protagonista
│   ├── Enemigo.java            # Clase base de enemigos
│   ├── Entidad.java            # Interfaz común
│   └── TipoEstado.java         # Estados del juego
├── strategy/                   # Patrón Strategy
│   ├── EstrategiaAtaque.java   # Interfaz de estrategias
│   ├── AtaquePedernal.java     # Ataque de fuego (x2 daño)
│   ├── AtaqueAjoVampiro.java   # Robo de vida
│   ├── AtaquePolipo.java       # Veneno + estado
│   ├── AtaqueCortante.java     # Daño normal + sangrado
│   ├── AtaquePerforante.java   # Daño perforante
│   └── AtaqueContundente.java  # Daño contundente + aturdimiento
├── factoryMethod/              # Patrón Factory Method
│   ├── FactoryEnemigos.java    # Interfaz de fábricas
│   ├── FactoryCloacas.java     # Fábrica del bioma Cloaca
│   ├── TipoEnemigo.java        # Tipos de enemigos
│   ├── Trivial.java            # Enemigo trivial
│   ├── Aereo.java              # Enemigo aéreo
│   ├── Tanque.java             # Enemigo tanque
│   └── Boss.java               # Enemigo jefe
└── decorator/                  # Patrón Decorator
    ├── EntidadItemDecorator.java # Decorador base
    ├── BrazaleteConPuas.java   # Duplica daño dado/recibido
    └── DadosMagnetita.java     # 1/7 probabilidad de esquivar
```

## 🔧 Patrones de Diseño Implementados

### 🎯 Etapa 1: Patrón Strategy
**Propósito:** Separar el algoritmo de ataque de la entidad que lo ejecuta.

**Implementación:**
- **`EstrategiaAtaque`**: Interfaz que define el contrato para cálculos de daño
- **Estrategias concretas**:
  - `AtaquePedernal`: Daño doble (fuego)
  - `AtaquePolipo`: Daño normal + estado envenenado
  - `AtaqueAjoVampiro`: Roba 50% del daño infligido como vida
  - `AtaqueCortante`: Daño normal + sangrado
  - `AtaqueContundente`: Daño normal + aturdimiento
  - `AtaquePerforante`: Daño perforante puro

**Beneficio:** Hornet puede cambiar dinámicamente su estilo de ataque en tiempo de ejecución.

### 🏭 Etapa 2: Patrón Factory Method
**Propósito:** Centralizar la creación de enemigos según el bioma.

**Implementación:**
- **`FactoryEnemigos`**: Interfaz para fábricas de enemigos
- **`FactoryCloacas`**: Implementación concreta para el bioma Cloaca
- **Tipos de enemigos**:
  - `Trivial`: Poca vida, daño bajo
  - `Aereo`: Enemigos voladores
  - `Tanque`: Mucha vida, poco daño
  - `Boss`: Alta vida y alto daño

**Beneficio:** El código cliente no conoce los detalles de instanciación, facilitando la extensión a nuevos biomas.

### ✨ Etapa 3: Patrón Decorator
**Propósito:** Añadir capacidades dinámicamente sin modificar la clase base.

**Implementación:**
- **`EntidadItemDecorator`**: Clase base abstracta para decoradores
- **Decoradores concretos**:
  - `BrazaleteConPuas`: Duplica el daño infligido y recibido
  - `DadosMagnetita`: 1/7 probabilidad de esquivar ataques
  - `Tobilleras de velocidad`: Aumenta la velocidad de movimiento

**Beneficio:** Hornet puede componer múltiples habilidades sin explosionar la jerarquía de clases.

## 🚀 Cómo Ejecutar

### Prerrequisitos
- Java 21 o superior
- IDE compatible con Java (Eclipse, IntelliJ, VS Code)

### Compilación y Ejecución
```bash
# Compilar
javac -d bin src/app/App.java src/entidades/*.java src/strategy/*.java src/factoryMethod/*.java src/decorator/*.java

# Ejecutar
java -cp bin app.App
```

### Ejecución en IDE
1. Importa el proyecto en tu IDE favorito
2. Ejecuta la clase `app.App` como aplicación Java

## 🎯 Características del Sistema

### Combate por Turnos
- Sistema de turnos alternados entre Hornet y enemigos
- Estados alterados (veneno, sangrado, aturdimiento, fuego)
- Gestión dinámica de vida y daño

### Sistema de Items
- **Estrategias de ataque**: Cambian el comportamiento de ataque
- **Items decoradores**: Modifican atributos y capacidades
- **Combinación flexible**: Múltiples items equipables simultáneamente

### Generación de Enemigos
- Enemigos específicos por bioma
- Estadísticas balanceadas por tipo
- Nombres contextuales al bioma

## 📈 Casos de Uso Ejemplificados

### Escenario 1: Combate Básico
```java
Hornet hornet = new Hornet("Hornet", 100, 15);
hornet.equiparAtaque(new AtaquePedernal());
Enemigo trivial = factory.crearEnemigo(TipoEnemigo.TRIVIAL);
// Combate por turnos...
```

### Escenario 2: Hornet con Múltiples Items
```java
Hornet hornet = new Hornet("Hornet", 100, 15);
hornet = new BrazaleteConPuas(hornet);    // Duplica daño
hornet = new DadosMagnetita(hornet);      // Posibilidad de esquivar
hornet.equiparAtaque(new AtaqueAjoVampiro()); // Robo de vida
```

## 🧪 Pruebas y Validación

El proyecto incluye escenarios de prueba que demuestran:
- Correcta aplicación de daño y estados
- Funcionamiento de las estrategias de ataque
- Comportamiento de los decoradores
- Generación adecuada de enemigos

## 🔮 Extensiones Futuras

- **Nuevos Biomas**: Bosque, Desierto, Ciudad Antigua
- **Más Items**: Armaduras, amuletos, armas especiales
- **Sistema de Niveles**: Progresión de stats
- **Combos y Habilidades**: Ataques especiales
- **Interfaz Gráfica**: Visualización del combate

## 📚 Referencias

- [Refactoring Guru - Patrones de Diseño](https://refactoring.guru)
- Principios SOLID
- Arquitectura limpia y mantenible

---

**Desarrollado con 💚 para demostrar patrones de diseño en Java**
