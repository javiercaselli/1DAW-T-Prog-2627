# Java desde cero

**1.º DAW · Programación** · Repaso de Navidad · Java 17 o posterior

Reserva 45–60 minutos por sesión. Dedica 10 minutos a predecir la salida, 15 a escribir y variar el ejemplo y el resto a resolver los dos ejercicios desde un archivo vacío. En los temas 9 y 10 puedes repartir el trabajo en dos días. Deja 90 minutos para el reto final.

**Cómo comprobar tu progreso.** Anota la entrada, la salida que esperas y la que obtienes. Si necesitas la solución, localiza la primera diferencia, ciérrala y vuelve a escribir esa parte. Al día siguiente cambia un dato límite y explica el resultado en voz alta.

**Ruta de recuperación.** Si te cuesta empezar, sigue los temas en orden. Si ya escribes programas sencillos, intenta primero Cambio, Media e Intercambio. Si salen sin ayuda, continúa con el teclado. Antes del reto, comprueba que sabes repetir una lectura incorrecta, recorrer una matriz rectangular y escribir una función que devuelva un booleano.

## Recorrido

- [01 · Primer programa y algoritmos](#tema-01)
- [02 · Tipos de datos y expresiones](#tema-02)
- [03 · Variables, constantes y operadores](#tema-03)
- [04 · Entrada por teclado](#tema-04)
- [05 · Salida, formato y color](#tema-05)
- [06 · Elegir un camino](#tema-06)
- [07 · Bucles y trazas](#tema-07)
- [08 · Recuperarse de una entrada incorrecta](#tema-08)
- [09 · Arrays y matrices](#tema-09)
- [10 · Funciones estáticas y bibliotecas](#tema-10)
- [11 · Reto final · Las últimas plazas](#tema-11)

Los programas completos están en `ejemplos`, `soluciones` y `biblioteca`. Edita este README.md para cambiar el curso en GitHub. Si modificas código, actualiza también el archivo Java correspondiente. La edición HTML es una copia independiente para leer sin conexión.

<a id="tema-01"></a>

## 01 · Primer programa y algoritmos

Una cafetería vende bocadillos a 3 € y agua a 1 €. Pides dos bocadillos y un agua. Antes de escribir código, anota qué datos conoces, qué operación harías y qué debería aparecer en pantalla.

![Esquema de Primer programa y algoritmos](diagramas/01.svg)

Un **algoritmo** es una secuencia finita y ordenada de pasos para resolver un problema. Un programa expresa esos pasos en un lenguaje que el ordenador puede ejecutar. En este curso, la consola será el lugar donde escribes datos y lees resultados.

### Prepara el entorno

Usa el JDK del aula, versión 17 o posterior. El JDK incluye el compilador y las herramientas para ejecutar Java. Si ya tienes un proyecto en el IDE, crea un archivo llamado `Pedido.java` en la carpeta de código fuente. Para estos primeros ejemplos deja el paquete sin nombre. Guarda en UTF-8 y respeta las mayúsculas.

**ejemplos/Pedido.java**

```java
public class Pedido {
    public static void main(String[] args) {
        // Primero se calcula la expresión entre paréntesis.
        System.out.println("Total del pedido");
        System.out.println((2 * 3 + 1) + " €");
    }
}
```

Lee el programa de fuera hacia dentro. `public class Pedido` da nombre al contenedor del código. `main` es el punto de entrada. Por ahora copia su cabecera completa. `static` permitirá ejecutar nuestras funciones sin crear objetos propios. Las llaves delimitan bloques. Cada instrucción de este ejemplo termina en punto y coma. Java ignora el comentario desde `//` hasta el final de la línea.

En el IDE, pulsa el botón de ejecución junto a `main`. En una terminal, sitúate en la carpeta del archivo y escribe estas órdenes, una por línea.

```bash
javac -version
javac -encoding UTF-8 Pedido.java
java Pedido
```

`javac` comprueba la sintaxis y genera `Pedido.class`. La máquina virtual de Java ejecuta ese código con `java Pedido`. Si cambias el fuente, vuelve a compilar. El resultado esperado es el siguiente.

```text
Total del pedido
7 €
```

### Aprende a localizar un fallo

Quita un punto y coma y compila. Lee el primer error, mira la línea indicada y la anterior. Repón el signo. Ahora sustituye el primer 2 por un 3. Compila bien, pero cobra 10 €. Es un error de lógica. Una prueba con respuesta conocida permite detectarlo.

> Antes de ejecutar cualquier ejemplo, escribe tu predicción. Si falla, señala la primera instrucción en la que tu predicción y el resultado se separan.

### Ahora te toca

**1. Cartel** · Muestra «Aula 1» y debajo «12 plazas». Calcula las plazas como tres filas de cuatro asientos.

**2. Cambio** · Pagas con 20 € el pedido inicial. Imprime el cambio calculado en una línea. Después cambia el número de aguas a dos. Debes obtener 13 € y después 12 €.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Cartel.java**

```java
public class Cartel {
    public static void main(String[] args) {
        System.out.println("Aula 1");
        System.out.println((3 * 4) + " plazas");
    }
}
```

**soluciones/Cambio.java**

```java
public class Cambio {
    public static void main(String[] args) {
        System.out.println((20 - (2 * 3 + 1)) + " €");
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-02"></a>

## 02 · Tipos de datos y expresiones

¿Guardarías el código postal 04001 como un número? Si desaparece el cero inicial cambia el dato. Elige el tipo según lo que necesitas hacer con el valor. Un **literal** es un valor escrito directamente en el código.

| Tipo | Qué representa | Ejemplo |
| --- | --- | --- |
| byte, short | Enteros de 8 y 16 bits con signo | 100, 20000 |
| int | Entero habitual de 32 bits | 250000 |
| long | Entero de 64 bits | 5000000000L |
| float | Decimal aproximado de 32 bits | 2.5f |
| double | Decimal aproximado de 64 bits | 2.5 |
| char | Una unidad de código UTF-16 | 'A' |
| boolean | Valor lógico | true, false |
| String | Cadena de texto | "04001" |

Los ocho tipos primitivos incluyen `byte` y `short` por separado. `String` es un tipo de referencia que usaremos como texto. Las comillas simples y dobles cumplen funciones distintas. `'7'` es un carácter, `"7"` es texto y `7` es un entero.

### Repartir sin perder la parte decimal

**ejemplos/Reparto.java**

```java
public class Reparto {
    public static void main(String[] args) {
        System.out.println(11 / 4);
        System.out.println(11 % 4);
        System.out.println(11 / 4.0);
        System.out.println("Total " + 2 + 3);
        System.out.println("Total " + (2 + 3));
    }
}
```

La división de dos enteros descarta la parte fraccionaria hacia cero. En el reparto salen 2 para cada uno y sobran 3. El operador `%` calcula ese resto. Con un operando decimal se obtiene 2.75. El operador `+` concatena si interviene texto. Las dos últimas líneas muestran «Total 23» y «Total 5».

Multiplicación, división y resto se evalúan antes que suma y resta. A igual prioridad, estas operaciones se agrupan de izquierda a derecha. Usa paréntesis para que otra persona entienda tu intención. En el código Java el separador decimal es el punto.

> Comprueba qué imprime `0.1 + 0.2`. Muchos decimales se almacenan de forma aproximada. En los ejercicios de dinero exacto puedes trabajar con céntimos enteros.

### Ahora te toca

**1. Minutos** · Convierte 137 minutos en horas y minutos usando división y resto. Comprueba también 59 y 60.

**2. Media** · Calcula la media de 5, 6 y 9. Predice qué cambia al dividir entre 3 en lugar de 3.0.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Minutos.java**

```java
public class Minutos {
    public static void main(String[] args) {
        System.out.println((137 / 60) + " h " + (137 % 60) + " min");
    }
}
```

**soluciones/Media.java**

```java
public class Media {
    public static void main(String[] args) {
        System.out.println((5 + 6 + 9) / 3.0);
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-03"></a>

## 03 · Variables, constantes y operadores

Ahora cambia el precio de los bocadillos en todos los cálculos del primer programa. ¿Cuántas líneas tendrías que revisar? Un nombre permite identificar un dato y reutilizarlo.

**ejemplos/Presupuesto.java**

```java
public class Presupuesto {
    public static void main(String[] args) {
        final int PRECIO = 3;
        int unidades = 4;
        int saldo = 20;
        saldo = saldo - unidades * PRECIO;
        unidades++;
        saldo -= 2;
        System.out.println("Unidades " + unidades);
        System.out.println("Quedan " + saldo);
    }
}
```

### Sigue los cambios a mano

Se compran cuatro unidades y se recibe una de regalo. Después se pagan 2 € de transporte. La declaración `int saldo` reserva un nombre de tipo entero. Inicializarlo le da su primer valor. Al asignar, primero se evalúa la parte derecha con los valores anteriores y después se sustituye el valor de la izquierda.

| Paso | unidades | saldo |
| --- | --- | --- |
| Inicio | 4 | 20 |
| Compra | 4 | 8 |
| Regalo | 5 | 8 |
| Transporte | 5 | 6 |

`unidades++` suma uno y `unidades--` resta uno. `saldo -= 2` equivale aquí a `saldo = saldo - 2`. También existen `+=`, `*=` y `/=`. Las constantes declaradas con `final` solo se asignan una vez. Usa nombres como `precioUnitario` y `MAXIMO_INTENTOS`. Las variables locales necesitan un valor antes de leerlas y solo se usan dentro del bloque donde se declaran, desde su declaración.

### Convertir y comparar

**ejemplos/Conversion.java**

```java
public class Conversion {
    public static void main(String[] args) {
        int puntos = 11;
        int partidas = 4;
        double mal = puntos / partidas;
        double bien = (double) puntos / partidas;
        int parteEntera = (int) bien;
        boolean supera = bien >= 2.5 && partidas > 0;
        System.out.println(mal + " " + bien + " " + parteEntera);
        System.out.println(supera);
    }
}
```

`mal` vale 2.0 porque la división entera ya ocurrió. El molde `(double)` convierte antes de dividir. Al convertir 2.75 a entero se pierde la fracción. Comprueba que el resultado cabe en el tipo elegido. Sumar 1 al máximo de `int` (2147483647) da un valor negativo por desbordamiento.

Las comparaciones `==`, `!=`, `<`, `<=`, `>` y `>=` producen un booleano. `&&` exige ambas condiciones, `||` al menos una y `!` invierte el resultado. Java deja de evaluar en cuanto conoce la respuesta. Así, `divisor != 0 && total / divisor > 2` protege la división entera.

### Ahora te toca

**1. Intercambio** · Intercambia dos enteros a y b que valen 8 y 3. Usa una variable auxiliar. ¿Qué valor perderías al empezar con a = b?

**2. Ocupacion** · Hay 7 plazas ocupadas de 12. Calcula el porcentaje con decimales y comprueba si queda al menos una plaza.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Intercambio.java**

```java
public class Intercambio {
    public static void main(String[] args) {
        int a = 8, b = 3;
        int auxiliar = a;
        a = b;
        b = auxiliar;
        System.out.println(a + " " + b);
    }
}
```

**soluciones/Ocupacion.java**

```java
public class Ocupacion {
    public static void main(String[] args) {
        final int CAPACIDAD = 12;
        int ocupadas = 7;
        double porcentaje = 100.0 * ocupadas / CAPACIDAD;
        System.out.println(porcentaje);
        System.out.println(ocupadas < CAPACIDAD);
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-04"></a>

## 04 · Entrada por teclado

El teclado envía texto. Si escribes 12, tu programa puede conservar esos dos caracteres o interpretarlos como un número. Vamos a resolver la misma tarea de dos formas. Introduce el nombre completo, la edad y la estatura, cada dato en una línea. Mostraremos la edad que tendrás dentro de un año.

### Leer líneas completas con BufferedReader

**ejemplos/FichaLineas.java**

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class FichaLineas {
    public static void main(String[] args) throws IOException {
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Nombre y apellidos > ");
        String nombre = teclado.readLine();
        System.out.print("Edad > ");
        int edad = Integer.parseInt(teclado.readLine().trim());
        System.out.print("Estatura en metros (punto) > ");
        double altura = Double.parseDouble(teclado.readLine().trim());
        System.out.println(nombre + " " + (edad + 1) + " " + altura);
    }
}
```

`System.in` es la entrada estándar. Copia la línea que prepara el lector una sola vez. `readLine()` devuelve la línea sin el salto final. Pulsar Intro sin escribir devuelve `""`. Si se termina la entrada devuelve `null`. En los primeros ejemplos suponemos que se proporcionan todas las líneas.

Lee la expresión de la edad desde dentro hacia fuera. `trim()` retira espacios exteriores habituales. `Integer.parseInt` convierte el texto en un entero. Si escribes «18 años» la conversión falla. El añadido `throws IOException` en la cabecera deja pasar posibles fallos de lectura. En el tema 8 veremos cómo tratarlos con `catch`.

![Esquema de Entrada por teclado](diagramas/04.svg)

También existe `System.console().readLine()`. Muchos IDE no proporcionan consola de sistema y `System.console()` puede valer `null`. Por eso usamos el lector anterior. `readLine()` siempre se escribe con L mayúscula en estos dos casos.

### Leer por partes con Scanner

**ejemplos/FichaScanner.java**

```java
import java.util.Scanner;
import java.util.Locale;

public class FichaScanner {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(Locale.US);
        System.out.print("Nombre y apellidos > ");
        String nombre = teclado.nextLine();
        System.out.print("Edad > ");
        int edad = teclado.nextInt();
        System.out.print("Estatura en metros (punto) > ");
        double altura = teclado.nextDouble();
        System.out.println(nombre + " " + (edad + 1) + " " + altura);
    }
}
```

| Necesito | Scanner | A partir de una línea de texto s |
| --- | --- | --- |
| Una palabra | next() | readLine() conserva la línea entera |
| Texto con espacios | nextLine() | Usar s directamente |
| Entero | nextInt() | Integer.parseInt(s.trim()) |
| Entero largo | nextLong() | Long.parseLong(s.trim()) |
| Decimal | nextDouble() | Double.parseDouble(s.trim()) |
| Primer carácter | next().charAt(0) | s.charAt(0) si hay texto |

`Scanner` separa los datos por espacios y saltos de línea de forma predeterminada. `next()` leería solo «Ana». La configuración regional afecta a `nextDouble()`. Fijamos `Locale.US` para introducir 1.72. Para trabajar con 1,72 usa `teclado.useLocale(Locale.forLanguageTag("es-ES"))`. Los métodos `parseDouble` y `parseInt` siguen sus propias reglas, independientes de esa configuración.

### El nombre que parece desaparecer

**ejemplos/Salto.java**

```java
import java.util.Scanner;

public class Salto {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int edad = teclado.nextInt();
        teclado.nextLine(); // Descarta el resto de la línea de edad.
        String nombre = teclado.nextLine();
        System.out.println(edad + " " + nombre);
    }
}
```

Prueba a quitar la línea comentada. Tras leer 18, queda el salto de línea. El primer `nextLine()` recoge lo que queda hasta ese salto, en este caso una cadena vacía. Si tecleas «18 Ana Ruiz» en una sola línea, descartar el resto también elimina el nombre. Decide primero el formato de entrada.

> Una alternativa sencilla consiste en leer siempre con `nextLine()` y convertir con `Integer.parseInt` o `Double.parseDouble`. Usa un único lector para `System.in` durante el programa. Las instrucciones `new` de los ejemplos preparan herramientas de la biblioteca de Java. Todo nuestro código seguirá en funciones estáticas.

### Ahora te toca

**1. Inscripcion** · Con Scanner, lee un número de dorsal y, en la línea siguiente, el nombre completo. Prueba con 42 y Luz del Río. Deben conservarse los espacios.

**2. Rectangulo** · Con readLine(), lee base y altura decimales en líneas distintas. Muestra área y perímetro. Prueba con 2.5 y 4. Deben salir 10 y 13.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Inscripcion.java**

```java
import java.util.Scanner;

public class Inscripcion {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int dorsal = teclado.nextInt();
        teclado.nextLine();
        String nombre = teclado.nextLine();
        System.out.println(dorsal + " - " + nombre);
    }
}
```

**soluciones/Rectangulo.java**

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Rectangulo {
    public static void main(String[] args) throws IOException {
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        double base = Double.parseDouble(teclado.readLine());
        double altura = Double.parseDouble(teclado.readLine());
        System.out.println(base * altura + " " + 2 * (base + altura));
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-05"></a>

## 05 · Salida, formato y color

Quieres imprimir un ticket con los precios alineados. Concatenar espacios a mano funciona hasta que cambia la longitud del producto. Vamos a reservar un ancho mínimo para cada columna.

**ejemplos/Ticket.java**

```java
import java.util.Locale;

public class Ticket {
    public static void main(String[] args) {
        System.out.print("Caja ");
        System.out.println(3);
        System.out.printf(Locale.US, "%-12s %3d %7.2f €%n", "Agua", 2, 2.5);
        System.out.printf(Locale.US, "%-12s %3d %7.2f €%n", "Bocadillo", 1, 3.0);
        System.out.printf("Descuento %d%%%n", 10);
    }
}
```

```text
Caja 3
Agua           2    2.50 €
Bocadillo      1    3.00 €
Descuento 10%
```

`print` deja el cursor al final del texto. `println` añade un salto de línea y se escribe con ele minúscula. `printf` utiliza una plantilla. Cada marcador de dato se corresponde, en orden, con un argumento. El formato cambia la presentación y conserva el valor original.

| Marcador | Efecto |
| --- | --- |
| %s, %d, %f | Texto, entero decimal, número de coma flotante |
| %c, %b | Carácter, booleano |
| %-12s | Texto a la izquierda en al menos 12 posiciones |
| %03d | Entero de al menos tres posiciones con ceros a la izquierda |
| %7.2f | Ancho mínimo 7, con dos decimales redondeados |
| %n, %% | Salto de línea de la plataforma, signo de porcentaje |

Prueba a pasar el entero `2` a `%.2f`. Se produce un error de formato. Usa `2.0` o una conversión a `double`. Si el texto es más largo que el ancho reservado, la columna crece.

### Caracteres especiales y Unicode

**ejemplos/Simbolos.java**

```java
public class Simbolos {
    public static void main(String[] args) {
        System.out.println("Nombre\tPuntos\nAna\t8");
        System.out.println("Dijo \"hola\" en C:\\curso");
        System.out.println("✓ \u2713  │ ┌─┐  π  ñ  €");
    }
}
```

`\n` cambia de línea, `\t` tabula, `\"` inserta comillas y `\\` una barra inversa. Unicode identifica caracteres. UTF-8 es una forma de codificarlos en bytes. El símbolo ✓ se puede escribir directamente o con su escape Unicode. Algunos símbolos, como muchos emojis, necesitan dos unidades `char`. Si ves cuadrados, revisa la fuente de la terminal. Si ves letras extrañas, revisa la codificación.

### Secuencias ANSI

**ejemplos/Avisos.java**

```java
public class Avisos {
    public static void main(String[] args) {
        final String ESC = "\u001B[";
        final String RESET = ESC + "0m";
        System.out.println(ESC + "1;32m✓ Correcto" + RESET);
        System.out.println(ESC + "3;33mRevisa la entrada" + RESET);
        System.out.println(ESC + "97;41m ERROR " + RESET);
        System.out.println(ESC + "38;2;40;160;210mAzul RGB" + RESET);
        System.out.println("Texto normal");
    }
}
```

Cada secuencia empieza con el carácter de escape y un corchete, combina códigos separados por punto y coma y termina en `m`. El estado permanece hasta cambiarlo. Restablécelo incluso si termina la línea.

| Estilo | Código |
| --- | --- |
| Normal, negrita o intensidad alta, cursiva, subrayado | 0, 1, 3, 4 |
| Negro, rojo, verde, amarillo | 30, 31, 32, 33 |
| Azul, magenta, cian, blanco | 34, 35, 36, 37 |
| Fondos en el mismo orden | 40 a 47 |
| Texto brillante y fondos brillantes | 90 a 97 y 100 a 107 |

El ejemplo RGB usa rojo 40, verde 160 y azul 210, cada componente entre 0 y 255. Algunas consolas ignoran la cursiva o muestran los códigos literalmente. Prueba en una terminal compatible y conserva siempre un aviso legible sin color.

### Ahora te toca

**1. Reloj** · Muestra las 7 horas y 5 minutos como 07:05 con printf y dos enteros.

**2. Resultado** · Muestra «Nota 8.50» en negrita y cian con dos decimales. La línea siguiente debe decir «Fin» con estilo normal.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Reloj.java**

```java
public class Reloj {
    public static void main(String[] args) {
        int horas = 7, minutos = 5;
        System.out.printf("%02d:%02d%n", horas, minutos);
    }
}
```

**soluciones/Resultado.java**

```java
import java.util.Locale;

public class Resultado {
    public static void main(String[] args) {
        System.out.printf(Locale.US, "\u001B[1;36mNota %.2f\u001B[0m%n", 8.5);
        System.out.println("Fin");
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-06"></a>

## 06 · Elegir un camino

Un programa recibe una nota entera. Antes de decidir si está aprobada, descarta los valores imposibles. Si compruebas primero si es mayor o igual que cinco, ¿qué sucede con el 12?

![Esquema de Elegir un camino](diagramas/06.svg)

**ejemplos/Calificacion.java**

```java
import java.util.Scanner;

public class Calificacion {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int nota = teclado.nextInt();
        if (nota < 0 || nota > 10) {
            System.out.println("Fuera de rango");
        } else if (nota >= 5) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Suspenso");
        }
    }
}
```

Un `if` ejecuta su bloque cuando la condición es verdadera. `else` cubre el camino alternativo y es opcional. En una cadena de `else if` se ejecuta la primera rama que encaja. Dos `if` independientes pueden ejecutar ambos bloques. Usa llaves aunque solo haya una instrucción. Un punto y coma justo detrás del paréntesis del `if` puede dejar el cuerpo vacío.

| Prueba | Primera condición | Segunda condición | Salida |
| --- | --- | --- | --- |
| -1 o 11 | Verdadera | Se omite | Fuera de rango |
| 0 o 4 | Falsa | Falsa | Suspenso |
| 5 o 10 | Falsa | Verdadera | Aprobado |

### Igualdad de textos y menús

**ejemplos/Menu.java**

```java
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String opcion = teclado.nextLine().trim();
        if (opcion.equalsIgnoreCase("ayuda")) {
            System.out.println("A para alta, B para baja");
        } else {
            switch (opcion) {
                case "A":
                    System.out.println("Alta");
                    break;
                case "B":
                    System.out.println("Baja");
                    break;
                default:
                    System.out.println("Opción desconocida");
            }
        }
    }
}
```

Para comparar el contenido de cadenas usa `equals` o `equalsIgnoreCase` si quieres ignorar mayúsculas. Con cadenas, `==` comprueba si las referencias apuntan al mismo objeto. Para comparar dos enteros sí usamos `==`.

`switch` sirve para alternativas concretas. En la forma clásica, `break` sale del selector. Elimina el primero y prueba «A». También se imprimirá «Baja». `default` recoge opciones sin coincidencia. Para intervalos suele ser más claro emplear `if`.

### Ahora te toca

**1. Paridad** · Lee un entero y clasifícalo como cero, par o impar. Prueba -3, 0 y 4. Recuerda que el resto de un impar negativo puede ser -1.

**2. Calculadora** · Lee dos enteros y después un operador +, - o /. Usa switch. Controla el cero y las opciones desconocidas. Con 7 2 / debe salir 3.5.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Paridad.java**

```java
import java.util.Scanner;

public class Paridad {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n = teclado.nextInt();
        if (n == 0) {
            System.out.println("Cero");
        } else if (n % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Impar");
        }
    }
}
```

**soluciones/Calculadora.java**

```java
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int a = teclado.nextInt(), b = teclado.nextInt();
        String op = teclado.next();
        switch (op) {
            case "+": System.out.println(a + b); break;
            case "-": System.out.println(a - b); break;
            case "/":
                if (b == 0) {
                    System.out.println("Divisor cero");
                } else {
                    System.out.println((double) a / b);
                }
                break;
            default: System.out.println("Operador desconocido");
        }
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-07"></a>

## 07 · Bucles y trazas

Necesitas sumar las ventas de varios días. Si conoces el número de días puedes contar vueltas. Si el usuario decide cuándo terminar, necesitas una condición de salida. Llamamos **iteración** a cada vuelta.

### for cuando conocemos el recorrido

**ejemplos/Ventas.java**

```java
public class Ventas {
    public static void main(String[] args) {
        int suma = 0;
        for (int i = 1; i <= 5; i++) {
            suma += i;
            System.out.println(i + " → " + suma);
        }
    }
}
```

La inicialización se ejecuta una vez. Antes de cada vuelta se comprueba la condición. Al terminar el cuerpo se actualiza `i` y se vuelve a comprobar. Aquí `i` es un contador y `suma` es un acumulador. Si declaras la suma dentro del cuerpo, la reinicias en cada vuelta.

![Esquema de Bucles y trazas](diagramas/07.svg)

| i | suma al entrar | suma al salir |
| --- | --- | --- |
| 1 | 0 | 1 |
| 2 | 1 | 3 |
| 3 | 3 | 6 |
| 4 | 6 | 10 |
| 5 | 10 | 15 |
| 6 | No entra | 15 |

### while, break y continue

**ejemplos/Promedio.java**

```java
import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int suma = 0, cantidad = 0;
        while (teclado.hasNextInt()) {
            int dato = teclado.nextInt();
            if (dato == 0) {
                break;
            }
            if (dato < 0) {
                continue;
            }
            suma += dato;
            cantidad++;
        }
        if (cantidad > 0) {
            System.out.println((double) suma / cantidad);
        } else {
            System.out.println("Sin datos");
        }
    }
}
```

Escribe `4 -2 8 0`. El 4 suma y cuenta. El -2 activa `continue` y salta a la siguiente comprobación. El 8 eleva la suma a 12 y el contador a 2. El 0 actúa como **centinela** y `break` termina el bucle más cercano sin procesarlo. La media vale 6.0. Si solo introduces 0, se evita dividir entre cero.

`while` puede ejecutar cero vueltas. Aquí `hasNextInt()` espera un dato y deja de repetir si llega texto o termina la entrada. En un `for`, `continue` pasa primero por la actualización. En un `while`, si dejas el incremento después de un `continue`, puedes quedarte atrapado en la misma vuelta.

### do-while cuando hay que preguntar al menos una vez

**ejemplos/Opcion.java**

```java
import java.util.Scanner;

public class Opcion {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;
        do {
            System.out.print("Elige 1 o 2 > ");
            opcion = teclado.nextInt();
        } while (opcion != 1 && opcion != 2);
        System.out.println("Elegida " + opcion);
    }
}
```

Aquí el punto y coma final sí es necesario. El bucle repite mientras la opción sea distinta de las dos válidas. Sustituye mentalmente `&&` por `||`. Incluso para 1 sería cierto que es distinto de 2, así que nunca terminaría.

### Ahora te toca

**1. Multiplos** · Recorre del 1 al 20 con for. Omite múltiplos de 3 con continue y termina al llegar a 11 con break. Deben aparecer 1 2 4 5 7 8 10.

**2. Triangulo** · Lee una altura positiva y dibuja filas de asteriscos desde uno hasta esa altura. Con 3 deben salir tres filas de longitudes 1, 2 y 3. Usa un bucle para las filas y otro para los símbolos.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Multiplos.java**

```java
public class Multiplos {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i == 11) break;
            if (i % 3 == 0) continue;
            System.out.print(i + " ");
        }
    }
}
```

**soluciones/Triangulo.java**

```java
import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int altura = teclado.nextInt();
        for (int fila = 1; fila <= altura; fila++) {
            for (int col = 1; col <= fila; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-08"></a>

## 08 · Recuperarse de una entrada incorrecta

Prueba el programa anterior con la palabra «tres». Java interrumpe la lectura al detectar que el dato no tiene el formato esperado. Una **excepción** permite transferir el control a un bloque que sepa gestionar ese fallo.

![Esquema de Recuperarse de una entrada incorrecta](diagramas/08.svg)

### Scanner y el dato que permanece pendiente

**ejemplos/NotaSegura.java**

```java
import java.util.Scanner;
import java.util.Locale;
import java.util.InputMismatchException;

public class NotaSegura {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(Locale.US);
        while (true) {
            System.out.print("Nota de 0 a 10 (punto decimal) > ");
            if (!teclado.hasNext()) break;
            try {
                double nota = teclado.nextDouble();
                if (nota >= 0 && nota <= 10) {
                    System.out.println("Aceptada " + nota);
                    break;
                }
                System.out.println("Fuera de rango");
            } catch (InputMismatchException error) {
                String incorrecto = teclado.next();
                System.out.println("No es un número válido > " + incorrecto);
            }
        }
    }
}
```

Si falla una instrucción del `try`, se omite lo que queda del bloque y se busca un `catch` compatible. Cuando `nextDouble()` falla, deja la palabra conflictiva pendiente. `next()` la consume. Sin esa línea el siguiente intento tropezaría con la misma palabra. Si quisieras descartar la línea entera usarías `nextLine()`.

| Entrada | ¿Se convierte? | Acción |
| --- | --- | --- |
| hola | No | Capturar y consumir la palabra |
| 12 | Sí | Avisar del rango |
| 7.5 | Sí | Mostrar y salir |

### readLine e Integer.parseInt

**ejemplos/EdadSegura.java**

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class EdadSegura {
    public static void main(String[] args) {
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            try {
                System.out.print("Edad de 0 a 120 > ");
                String linea = teclado.readLine();
                if (linea == null) break;
                int edad = Integer.parseInt(linea.trim());
                if (edad >= 0 && edad <= 120) {
                    System.out.println("Edad " + edad);
                    break;
                }
                System.out.println("Fuera de rango");
            } catch (NumberFormatException error) {
                System.out.println("Escribe un entero");
            } catch (IOException error) {
                System.out.println("No se pudo leer la entrada");
                break;
            }
        }
    }
}
```

Separar la lectura y la conversión permite comprobar el fin de entrada. Si sabes que hay línea, puedes escribir `Integer.parseInt(teclado.readLine())`. Cuando falla la conversión, el lector ya consumió la línea. Leer de nuevo dentro del `catch` descartaría el intento siguiente.

> Un número demasiado grande para `int` también falla al convertirlo. Un entero válido como 150 se convierte correctamente y lo rechaza el `if`. Captura el fallo específico y explica qué se espera del siguiente intento.

### Ahora te toca

**1. Dado** · Con Scanner, insiste hasta leer un entero de 1 a 6. Prueba «seis», 7 y 6. Los dos primeros intentos deben producir avisos diferentes.

**2. SumaValida** · Con readLine, suma tres enteros válidos. Las líneas erróneas no cuentan. Prueba 2, una línea vacía, x, 3 y 4. Debe salir 9.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Dado.java**

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Dado {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        while (teclado.hasNext()) {
            try {
                int n = teclado.nextInt();
                if (n >= 1 && n <= 6) {
                    System.out.println("Cara " + n);
                    break;
                }
                System.out.println("Solo de 1 a 6");
            } catch (InputMismatchException error) {
                teclado.next();
                System.out.println("Se espera un entero");
            }
        }
    }
}
```

**soluciones/SumaValida.java**

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class SumaValida {
    public static void main(String[] args) {
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        int cantidad = 0;
        long suma = 0;
        while (cantidad < 3) {
            try {
                String s = teclado.readLine();
                if (s == null) break;
                suma += Integer.parseInt(s.trim());
                cantidad++;
            } catch (NumberFormatException error) {
                System.out.println("Repite el entero");
            } catch (IOException error) {
                System.out.println("Error de lectura");
                break;
            }
        }
        if (cantidad == 3) System.out.println("Suma " + suma);
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-09"></a>

## 09 · Arrays y matrices

Para calcular una media basta con acumular. Para indicar después qué notas superan esa media necesitas volver a consultar cada dato. Un **array** agrupa valores del mismo tipo en posiciones numeradas. Su longitud queda fijada al crearlo.

![Esquema de Arrays y matrices](diagramas/09-vector.svg)

`int[] notas = new int[4];` crea cuatro posiciones inicialmente a cero. `notas[1] = 4;` cambia la segunda. Los valores iniciales son cero para números, `false` para booleanos y `null` para referencias como String. Si ya conoces los datos, usa la lista entre llaves.

**ejemplos/Notas.java**

```java
public class Notas {
    public static void main(String[] args) {
        int[] notas = {8, 4, 9, 7};
        int suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        double media = (double) suma / notas.length;
        System.out.println("Media " + media);
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > media) {
                System.out.println("Índice " + i + " → " + notas[i]);
            }
        }
    }
}
```

El primer recorrido obtiene 28. El segundo compara cada valor con 7.0. Solo se imprimen las notas de los índices 0 y 2. El último índice válido es `length - 1`. Usar `<= notas.length` provocaría `ArrayIndexOutOfBoundsException`. Antes de calcular una media con un array de longitud variable, comprueba que no esté vacío.

### Buscar la primera coincidencia

**ejemplos/Busqueda.java**

```java
import java.util.Scanner;

public class Busqueda {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {2, 7, 5, 7};
        int buscado = teclado.nextInt();
        int posicion = -1;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                posicion = i;
                break;
            }
        }
        System.out.println("Posición " + posicion);
    }
}
```

El -1 indica ausencia porque nunca es un índice válido. Busca el 7 sin el `break` y obtendrás 3, la última coincidencia. Para recorrer valores sin necesitar sus índices también puedes escribir `for (int n : numeros) { System.out.println(n); }`.

### Dos dimensiones

Imagina dos filas de butacas con tres columnas. Un 1 indica reserva y un 0 indica plaza libre. La posición `sala[1][0]` es la primera butaca de la segunda fila.

![Esquema de Arrays y matrices](diagramas/09.svg)

**ejemplos/Sala.java**

```java
public class Sala {
    public static void main(String[] args) {
        int[][] sala = {{0, 1, 0}, {1, 1, 0}};
        int libres = 0;
        for (int f = 0; f < sala.length; f++) {
            for (int c = 0; c < sala[f].length; c++) {
                if (sala[f][c] == 0) {
                    libres++;
                    System.out.print("· ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
        System.out.println("Libres " + libres);
    }
}
```

```text
· X ·
X X ·
Libres 3
```

`new int[2][3]` crea dos filas de tres enteros. `sala.length` cuenta filas y `sala[f].length` cuenta columnas de la fila actual. El bucle interior vuelve a empezar en cero con cada fila. El salto de línea se hace cuando termina una fila completa. Prueba una matriz rectangular para descubrir si has intercambiado los límites.

### Ahora te toca

**1. Maximo** · Con los valores -8, -3, -9 y -3, muestra el máximo y su primer índice. Debe salir -3 en el índice 1. Piensa por qué empezar el máximo en 0 sería un error.

**2. Filas** · Calcula por separado la suma de cada fila de la matriz {{1,2,3},{4,5,6}}. Deben salir 6 y 15. Decide dónde reiniciar el acumulador.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Maximo.java**

```java
public class Maximo {
    public static void main(String[] args) {
        int[] datos = {-8, -3, -9, -3};
        int mejor = 0;
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > datos[mejor]) mejor = i;
        }
        System.out.println(datos[mejor] + " en " + mejor);
    }
}
```

**soluciones/Filas.java**

```java
public class Filas {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}};
        for (int f = 0; f < m.length; f++) {
            int suma = 0;
            for (int c = 0; c < m[f].length; c++) {
                suma += m[f][c];
            }
            System.out.println(suma);
        }
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-10"></a>

## 10 · Funciones estáticas y bibliotecas

Al revisar un programa largo, intenta nombrar cada tarea con un verbo. Leer una opción, calcular una media y mostrar un resultado son tareas que puedes aislar y probar. En Java las funciones que escribimos dentro de una clase se llaman métodos. Todos los nuestros serán `static`.

![Esquema de Funciones estáticas y bibliotecas](diagramas/10.svg)

**ejemplos/Funciones.java**

```java
public class Funciones {
    public static void main(String[] args) {
        double resultado = media(7, 8);
        mostrar(resultado);
    }

    static double media(int a, int b) {
        return (a + (double) b) / 2;
    }

    static void mostrar(double valor) {
        System.out.println("Media " + valor);
    }
}
```

Lee primero el `main`. Al llamar a `media`, los argumentos 7 y 8 se copian en los parámetros locales `a` y `b`. La ejecución pasa a la función. `return` termina esa llamada y devuelve un valor del tipo indicado en la cabecera. La ejecución continúa en el punto de llamada y se guarda 7.5 en `resultado`.

`mostrar` recibe un valor, lo imprime y termina. `void` indica que no devuelve ningún valor. No puedes asignar su llamada a una variable. Escribe cada función dentro de las llaves de la clase y fuera de las de `main`. El orden de las definiciones no cambia el punto de entrada.

### ¿Qué puede cambiar una función?

**ejemplos/Cambios.java**

```java
public class Cambios {
    public static void main(String[] args) {
        int numero = 4;
        int[] datos = {4};
        cambiar(numero, datos);
        System.out.println(numero + " " + datos[0]);
    }

    static void cambiar(int n, int[] valores) {
        n++;
        valores[0]++;
    }
}
```

Java pasa los argumentos por valor. Para el entero se copia el 4 y modificar la copia deja intacto `numero`. Para el array se copia la referencia. Ambas referencias permiten llegar al mismo array, por eso cambia la casilla. Reasignar el parámetro a otro array solo cambiaría la copia de la referencia. Por la misma razón, `int[] copia = datos;` comparte el array. Para copiar sus elementos enteros puedes usar `datos.clone()`.

### Una biblioteca en otro fichero

En la carpeta `biblioteca` crea dos subcarpetas, `utilidades` y `app`. Cada declaración `package` identifica el paquete del fichero. La clase y el método que utilizamos desde otro paquete deben ser accesibles. Aquí ambos son `public`.

**biblioteca/utilidades/Estadistica.java**

```java
package utilidades;

public class Estadistica {
    public static int contarDesde(int[] datos, int limite) {
        int total = 0;
        for (int n : datos) {
            if (n >= limite) total++;
        }
        return total;
    }
}
```

**biblioteca/app/Informe.java**

```java
package app;

import utilidades.Estadistica;
import static utilidades.Estadistica.contarDesde;

public class Informe {
    public static void main(String[] args) {
        int[] notas = {4, 5, 7, 9};
        System.out.println(Estadistica.contarDesde(notas, 5));
        System.out.println(contarDesde(notas, 7));
    }
}
```

El primer `import` permite usar el nombre corto de la clase. El segundo permite llamar directamente al método estático. Los mostramos juntos para comparar las dos llamadas. En tus ejercicios puedes elegir una sola forma. Con `import java.util.Scanner;` también acortabas un nombre. `String`, `Integer` y `System` pertenecen a `java.lang`, disponible automáticamente.

Desde la carpeta `biblioteca`, ejecuta lo siguiente. El parámetro `-d` indica dónde guardar los archivos compilados. `-cp` dice a Java dónde buscarlos. En un IDE usa `biblioteca` como raíz de código fuente.

```bash
javac -encoding UTF-8 -d bin utilidades/Estadistica.java app/Informe.java
java -cp bin app.Informe
```

Deben aparecer 3 y 2, en líneas distintas. Cambia el límite a 10 y comprueba que devuelve 0. Si aparece «package ... does not exist», comprueba desde qué carpeta compilas y si coincide el nombre del paquete con la ruta.

### Ahora te toca

**1. Contador** · Escribe una función estática que devuelva cuántos pares hay en un array. Con 0, 3, -2 y 8 debe devolver 3. Con un array vacío, 0.

**2. Reserva** · Escribe una función que reciba una matriz de butacas, fila y columna desde cero. Devuelve false si la posición no existe o está ocupada. Si está libre, resérvala y devuelve true. Prueba dos veces la misma plaza y después una fila negativa.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/Contador.java**

```java
public class Contador {
    public static void main(String[] args) {
        int[] datos = {0, 3, -2, 8};
        System.out.println(contarPares(datos));
        System.out.println(contarPares(new int[0]));
    }

    static int contarPares(int[] datos) {
        int total = 0;
        for (int n : datos) {
            if (n % 2 == 0) total++;
        }
        return total;
    }
}
```

**soluciones/Reserva.java**

```java
public class Reserva {
    public static void main(String[] args) {
        int[][] sala = new int[2][3];
        System.out.println(reservar(sala, 0, 2));
        System.out.println(reservar(sala, 0, 2));
        System.out.println(reservar(sala, -1, 0));
    }

    static boolean reservar(int[][] sala, int f, int c) {
        if (f < 0 || f >= sala.length) return false;
        if (c < 0 || c >= sala[f].length) return false;
        if (sala[f][c] != 0) return false;
        sala[f][c] = 1;
        return true;
    }
}
```

</details>

[Volver al índice](#recorrido)

<a id="tema-11"></a>

## 11 · Reto final · Las últimas plazas

Programa una partida contra el ordenador. En una sala de 3 filas por 4 columnas se han liberado doce plazas. Tú marcas una plaza libre con X y el ordenador otra con O. Gana quien complete una fila horizontal de cuatro marcas propias. Si se agotan las plazas sin ganador, hay empate. Las columnas y diagonales no cuentan.

### Construye el programa por etapas

**1. Dibuja la sala.** Usa una matriz de enteros. El 0 representa una plaza libre, el 1 al jugador y el 2 al ordenador. Muestra números de fila y columna desde 1. Comprueba el dibujo con dos marcas colocadas a mano.

**2. Lee una jugada.** Pide primero la fila y después la columna. Admite solo enteros en rango y convierte cada coordenada a índice restando uno. Si se repite una plaza, vuelve a pedir ambas coordenadas sin perder el turno.

**3. Comprueba el resultado.** Tras cada marca revisa si se ha completado una fila. Después comprueba el empate. Prueba la victoria con una fila preparada antes de añadir la jugada aleatoria.

**4. Añade el rival.** Cuenta huecos, elige al azar un número entre 0 y el número de huecos menos uno y recorre las plazas libres hasta llegar a la elegida. Así el ordenador siempre encuentra una si existe. Usa `(int) (Math.random() * libres)`. Los paréntesis importan porque `Math.random()` produce un decimal desde 0 incluido hasta 1 excluido.

**5. Integra los turnos.** Empieza la persona. Tras una jugada válida imprime el tablero, comprueba el final y cambia de turno solo si continúa la partida. Separa lectura, dibujo, turno automático y victoria en funciones.

```text
  1 2 3 4
1 · · · ·
2 · · · ·
3 · · · ·
Fila > 2
Columna > 3
  1 2 3 4
1 · · · ·
2 · · X ·
3 · · · ·
Turno del ordenador
  1 2 3 4
1 O · · ·
2 · · X ·
3 · · · ·
```

### Pruebas antes de mirar la solución

| Situación | Resultado esperado |
| --- | --- |
| Escribes hola, después 0 y después 3 como fila | Dos avisos y se acepta la fila 3 |
| Eliges una plaza marcada | Se repite el turno de la persona |
| Solo queda libre la esquina inferior derecha | El ordenador ocupa esa plaza si le toca |
| Una fila X X X X u O O O O | Gana el jugador correspondiente |
| Tres filas llenas X O X O / O X O X / X O X O | Empate |
| La última jugada completa una fila | La victoria tiene prioridad |

> Intenta resolverlo en 90 minutos. Si te atascas, comprueba una función con datos fijos y vuelve después a la partida. Para explicar tu solución, señala dónde evitas sobrescribir una plaza y por qué el ordenador nunca recibe una sala llena.

### Compara tu versión

**1. UltimasPlazas** · Solución completa del reto. Compara tus funciones con las de esta versión. Localiza el contador de huecos y explica por qué solo se reduce después de una jugada válida.

<details>
<summary>Ver soluciones y comparar</summary>

**soluciones/UltimasPlazas.java**

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class UltimasPlazas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[][] sala = new int[3][4];
        int libres = sala.length * sala[0].length;
        int turno = 1;
        dibujar(sala);
        while (libres > 0) {
            if (turno == 1) {
                int f = leer(teclado, "Fila", sala.length);
                if (f < 0) return;
                int c = leer(teclado, "Columna", sala[f].length);
                if (c < 0) return;
                if (sala[f][c] != 0) {
                    System.out.println("Plaza ocupada");
                    continue;
                }
                sala[f][c] = 1;
            } else {
                System.out.println("Turno del ordenador");
                jugar(sala, libres);
            }
            libres--;
            dibujar(sala);
            if (gana(sala, turno)) {
                if (turno == 1) System.out.println("Has ganado");
                else System.out.println("Gana el ordenador");
                return;
            }
            turno = 3 - turno; // 1 pasa a 2 y 2 pasa a 1.
        }
        System.out.println("Empate");
    }

    static int leer(Scanner teclado, String nombre, int max) {
        while (true) {
            System.out.print(nombre + " > ");
            if (!teclado.hasNext()) return -1;
            try {
                int valor = teclado.nextInt();
                if (valor >= 1 && valor <= max) return valor - 1;
                System.out.println("Elige de 1 a " + max);
            } catch (InputMismatchException error) {
                teclado.next();
                System.out.println("Escribe un entero");
            }
        }
    }

    static void dibujar(int[][] sala) {
        char[] marcas = {'·', 'X', 'O'};
        System.out.print("  ");
        for (int c = 1; c <= sala[0].length; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
        for (int f = 0; f < sala.length; f++) {
            System.out.print((f + 1) + " ");
            for (int valor : sala[f]) System.out.print(marcas[valor] + " ");
            System.out.println();
        }
    }

    static void jugar(int[][] sala, int libres) {
        int elegido = (int) (Math.random() * libres);
        for (int f = 0; f < sala.length; f++) {
            for (int c = 0; c < sala[f].length; c++) {
                if (sala[f][c] != 0) continue;
                if (elegido == 0) {
                    sala[f][c] = 2;
                    return;
                }
                elegido--;
            }
        }
    }

    static boolean gana(int[][] sala, int jugador) {
        for (int[] fila : sala) {
            boolean completa = true;
            for (int plaza : fila) {
                if (plaza != jugador) {
                    completa = false;
                    break;
                }
            }
            if (completa) return true;
        }
        return false;
    }
}
```

</details>

[Volver al índice](#recorrido)
