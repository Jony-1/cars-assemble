# ¡Coches, ensamblar!

Bienvenido a ¡Coches, ensamblar! en la pista de Java de Exercism.
Si necesitas ayuda para ejecutar las pruebas o enviar tu código, consulta `HELP.md`.
Si te quedas atascado en el ejercicio, mira `HINTS.md`, pero intenta resolverlo sin usarlos primero :)

## Introducción

## Números

Hay dos tipos diferentes de números en Java:

- Enteros: números sin dígitos detrás del separador decimal (números enteros).
  Ejemplos: `-6`, `0`, `1`, `25`, `976` y `-500000`.
- Números de punto flotante: números con cero o más dígitos detrás del separador decimal.
  Ejemplos: `-20.4`, `0.1`, `2.72`, `16.984025` y `1024.0`.

Los dos tipos numéricos más comunes en Java son `int` y `double`.
Un `int` es un entero de 32 bits y un `double` es un número de punto flotante de 64 bits.

Las operaciones aritméticas se realizan usando los operadores aritméticos estándar.
Los números se pueden comparar usando los operadores de comparación numérica estándar (p. ej. `5 > 4` y `4 <= 5`) y los operadores de igualdad (`==`) y desigualdad (`!=`).

Java tiene dos tipos de conversiones numéricas:

1. Conversiones implícitas: no se perderán datos y no se requiere sintaxis adicional.
2. Conversiones explícitas: los datos podrían perderse y se requiere sintaxis adicional en forma de un _cast_.

Como un `int` tiene menos precisión que un `double`, convertir de `int` a `double` es seguro y por tanto es una conversión implícita.
Sin embargo, convertir de `double` a `int` podría provocar pérdida de datos, por lo que requiere una conversión explícita.

## Sentencias If-Else

### La sentencia _if-then_

La sentencia de control más básica en Java es la sentencia _if-then_.
Esta sentencia se usa para ejecutar una sección de código sólo si una condición particular es `true`.
Una sentencia _if-then_ se define usando la cláusula `if`:

```java
class Car {
    void drive() {
        // la cláusula "if": el coche necesita tener combustible para conducir
        if (fuel > 0) {
            // la cláusula "then": el coche conduce, consumiendo combustible
            fuel--;
        }
    }
}
```

En el ejemplo anterior, si el coche no tiene combustible, llamar al método `Car.drive` no hará nada.

### La sentencia _if-then-else_

La sentencia _if-then-else_ proporciona una ruta alternativa de ejecución cuando la condición en la cláusula `if` evalúa a `false`.
Esta ruta alternativa de ejecución sigue a una cláusula `if` y se define usando la cláusula `else`:

```java
class Car {
    void drive() {
        if (fuel > 0) {
            fuel--;
        } else {
            stop();
        }
    }
}
```

En el ejemplo anterior, si el coche no tiene combustible, llamar al método `Car.drive` llamará a otro método para detener el coche.

La sentencia _if-then-else_ también soporta múltiples condiciones usando la cláusula `else if`:

```java
class Car {
    void drive() {
        if (fuel > 5) {
            fuel--;
        } else if (fuel > 0) {
            turnOnFuelLight();
            fuel--;
        } else {
            stop();
        }
    }
}
```

En el ejemplo anterior, conducir el coche cuando el combustible es menor o igual a `5` hará que el coche siga conduciendo, pero encenderá la luz de combustible.
Cuando el combustible llegue a `0`, el coche dejará de conducir.

## Instrucciones

En este ejercicio escribirás código para analizar la producción de una línea de ensamblaje en una fábrica de automóviles. La velocidad de la línea de ensamblaje puede variar de `0` (apagada) a `10` (máxima).

En su velocidad más baja (`1`), se producen `221` coches por hora. La producción aumenta linealmente con la velocidad. Así que con la velocidad ajustada a `4`, debería producir `4 * 221 = 884` coches por hora. Sin embargo, las velocidades más altas aumentan la probabilidad de que se produzcan coches defectuosos, que luego deben descartarse. La siguiente tabla muestra cómo la velocidad influye en la tasa de éxito:

- `1` a `4`: 100% de tasa de éxito.
- `5` a `8`: 90% de tasa de éxito.
- `9`: 80% de tasa de éxito.
- `10`: 77% de tasa de éxito.

Tienes dos tareas.

## 1. Calcular la tasa de producción por hora

Implementa el método `CarsAssemble.productionRatePerHour()` para calcular la tasa de producción por hora de la línea de ensamblaje, teniendo en cuenta la velocidad actual de la línea y la tasa de éxito:

```java
CarsAssemble.productionRatePerHour(6)
// => 1193.4
```

Ten en cuenta que el valor devuelto es un `double`.

## 2. Calcular el número de unidades de trabajo producidas por minuto

Implementa el método `CarsAssemble.workingItemsPerMinute()` para calcular cuántos coches útiles se producen por minuto:

```java
CarsAssemble.workingItemsPerMinute(6)
// => 19
```

Ten en cuenta que el valor devuelto es un `int`.

## Fuente

### Creado por

- @TalesDias