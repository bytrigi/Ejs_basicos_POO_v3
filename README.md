Aquí lo tienes **reescrito y formateado en Markdown**, ideal para un **README o apuntes**:

---

# Introducción

Esta semana estamos continuando los ejercicios de la semana anterior.

Antes de continuar con nuevos conceptos, vamos a machacar un poco el concepto de **arrays de objetos**. De la misma forma que antes teníamos arrays de enteros u otros tipos básicos, también podemos tener **arrays de objetos**.

Por ejemplo:

```java
Luchador[] luchadores = new Luchador[10];
```

Esto crearía un array con **10 posiciones** para almacenar luchadores. Cuando hagamos:

```java
luchadores[0] = new Luchador("Pepe", 250);
```

En la posición `0` del array `luchadores` guardaremos el objeto `Luchador` que hemos creado.

Si la clase `Luchador` tiene los métodos `getNombre()` y `getVida()`, podríamos hacer:

```java
System.out.println(
  "El luchador " + luchadores[0].getNombre() +
  " tiene de vida: " + luchadores[0].getVida()
);
```

---

# Ejercicios básicos

En todos estos ejercicios, vosotros tenéis que decidir qué **constructores**, **getters**, **setters** y otros métodos crear.

> ⚠️ **No creéis métodos innecesarios.**

---

## Ejercicio 1

Crea una clase `Alumno` con los atributos:

* nombre
* nota

Desde el `main`:

* Crea un array de **5 alumnos** con datos inventados.
* Crea un método `mostrarDatos` en la clase `Alumno` que imprima por pantalla la información del alumno.
* Recorre el array y muestra el nombre y la nota de cada alumno llamando a dicho método.

---

## Ejercicio 2

Usando la clase `Alumno` del ejercicio anterior:

* Recorre el array y muestra solo los alumnos que tengan una **nota mayor o igual a 5**.
* El filtrado debe hacerse usando un `if` dentro del bucle.
* Si no creaste los *getters* necesarios, créalos.

---

## Ejercicio 3

A partir del mismo array de alumnos:

* Calcula la **nota media** del grupo.
* Muestra el resultado por pantalla.

❌ No se permite acceder directamente a los atributos desde el `main`; usa métodos de la clase `Alumno`.

---

## Ejercicio 4

Recorre el array de alumnos y muestra el **nombre del alumno con la nota más alta**.

* Si hay varios con la misma nota, muestra solo uno de ellos.

---

## Ejercicio 4B

Haz el ejercicio 4, pero:

* Si hay varios alumnos con la nota más alta, **muéstralos todos**.

💡 *Hint:*
Primero necesitas un bucle para obtener la nota más alta, y luego otro bucle para recorrer de nuevo todos los objetos.

---

## Ejercicio 5

* Pide por teclado un nombre.
* Comprueba si existe un alumno con ese nombre dentro del array.
* Si existe, muestra su nota.
* Si no, muestra un mensaje indicando que no se ha encontrado.

---

## Ejercicio 6

Crea una clase `Jugador` con los atributos:

* nombre
* vida

Desde el `main`:

* Crea un array de **4 jugadores**.
* Recorre el array y muestra solo los jugadores que sigan vivos (**vida mayor que 0**).

---

## Ejercicio 7

Con el mismo array de jugadores:

* Cuenta cuántos jugadores están muertos (**vida igual a 0**).
* Muestra el resultado por pantalla.

---

## Ejercicio 8

Recorre el array de jugadores y:

* Reduce la vida de todos los jugadores en **10 puntos** llamando a un método `recibirDanio`.
* La vida **no puede ser negativa**.

---

## Ejercicio 9

Crea una clase `Producto` con los atributos:

* nombre
* precio

Desde el `main`:

* Crea un array de productos.
* Pide por teclado un **precio mínimo** (una sola vez).
* Recorre el array y muestra solo los productos cuyo precio sea **mayor** que el valor introducido.

⚠️ El valor **no se pide para cada producto**, solo una vez antes del bucle.

---

## Ejercicio 10

Usando el array de productos:

* Busca el **producto más caro**.
* Muestra su nombre y su precio.
* El cálculo debe hacerse recorriendo el array con un bucle.

---

## Extra

Si en un bucle hacemos:

```java
for (int i = 0; i < luchadores.length; i++) {
  Luchador esteLuchador = luchadores[i];
}
```

👉 **NO** estamos creando un luchador nuevo.
La variable `esteLuchador` simplemente apunta al objeto que hay en la posición `i` del array en esa iteración.

Llamar a métodos de:

```java
luchadores[i]
```

o de:

```java
esteLuchador
```

es **equivalente**, ya que actúan sobre **el mismo objeto**.

---