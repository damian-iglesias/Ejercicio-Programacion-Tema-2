# BC2 - Programación Orientada a Objetos (POO)

Ejercicios prácticos de **Programación Orientada a Objetos** del módulo DAM (Desarrollo de Aplicaciones Multiplataforma).
---

## Índice

**Ejercicios prácticos obligatorios**

1. [Pelicula](#ejercicio-1--pelicula)
2. [CuentaBancaria](#ejercicio-2--cuentabancaria)
3. [Automovil](#ejercicio-3--automovil)
4. [Estudiante](#ejercicio-4--estudiante)
5. [Profesor](#ejercicio-5--profesor)
6. [Referencias y paso de parámetros](#ejercicio-6--referencias-y-paso-de-parámetros)
7. [Sobrecarga de métodos](#ejercicio-7--sobrecarga-de-métodos)
8. [equals y hashCode](#ejercicio-8--equals-y-hashcode)
9. [Clases internas y anidadas](#ejercicio-9--clases-internas-y-anidadas)
10. [Constructores y composición](#ejercicio-10--constructores-y-composición)
11. [Vehiculo, Coche y Moto](#ejercicio-11--vehiculo-coche-y-moto)
12. [Empleado, Gerente y Desarrollador](#ejercicio-12--empleado-gerente-y-desarrollador)
13. [Herencia o composición](#ejercicio-13--herencia-o-composición)
14. [Producto, Electronico y Alimento](#ejercicio-14--producto-electronico-y-alimento)
15. [Cuenta, CuentaAhorros y CuentaCorriente](#ejercicio-15--cuenta-cuentaahorros-y-cuentacorriente)
16. [Instrumento y polimorfismo](#ejercicio-16--instrumento-y-polimorfismo)
17. [Suscripcion abstracta](#ejercicio-17--suscripcion-abstracta)
18. [Volador](#ejercicio-18--volador)
19. [Comparable](#ejercicio-19--comparable)
20. [Interfaces que extienden interfaces](#ejercicio-20--interfaces-que-extienden-interfaces)
21. [Combinar extends e implements](#ejercicio-21--combinar-extends-e-implements)
22. [Tratamiento de excepciones y try-with-resources](#ejercicio-22--tratamiento-de-excepciones-y-try-with-resources)
23. [Calculadora y OperacionNoValidaException](#ejercicio-23--calculadora-y-operacionnovalidaexception)
24. [Articulo y PrecioInvalidoException](#ejercicio-24--articulo-y-precioinvalidoexception)
25. [Excepciones encadenadas](#ejercicio-25--excepciones-encadenadas)

---

## Ejercicio 1 – Pelicula

Crea la clase `Pelicula` con los atributos privados `titulo`, `director` y `duracionMinutos`.

- Constructor con los tres atributos que use los setters. Así la validación se escribe una sola vez y nunca existe una película en estado inválido.
- Getters y setters de los tres atributos.
- `setTitulo` y `setDirector` no admiten valores nulos ni vacíos. `setDuracionMinutos` solo admite valores mayores que 0.
- Un valor inválido lanza `IllegalArgumentException` con un mensaje claro.
- `toString()` y un método `mostrarInformacion()`.

**Clase de prueba:** `TestPelicula`. Crea una película, muéstrala, modifica sus atributos y comprueba que un valor inválido lanza la excepción (captúrala con `try-catch` y muestra el mensaje).


### Captura de ejecución

![Ejecución del ejercicio 1](capturas/ejercicio1.png)

---

## Ejercicio 2 – CuentaBancaria

Crea la clase `CuentaBancaria` con los atributos privados `titular` y `saldo`.

- Constructor con el titular y el saldo inicial. El titular no puede ser nulo ni vacío y el saldo inicial no puede ser negativo.
- Getters de ambos atributos. `saldo` no tiene setter: solo cambia con `ingresar` y `retirar`.
- `ingresar(double cantidad)`: la cantidad debe ser mayor que 0.
- `retirar(double cantidad)`: la cantidad debe ser mayor que 0 y no puede superar el saldo.
- `toString()`.

**Clase de prueba:** `TestCuentaBancaria`. Incluye un retiro mayor que el saldo y un ingreso negativo, y muestra el saldo final.


### Captura de ejecución

![Ejecución del ejercicio 2](capturas/ejercicio2.png)

---

## Ejercicio 3 – Automovil

Crea la clase `Automovil` con los atributos privados `marca`, `modelo` y `anio`.

- Constante `public static final int ANIO_PRIMER_AUTOMOVIL = 1886`.
- Constructor, getters, setters, `toString()` y `mostrarInformacion()`.
- `setAnio` rechaza años menores que `ANIO_PRIMER_AUTOMOVIL`. `marca` y `modelo` no pueden estar vacíos.

**Clase de prueba:** `TestAutomovil`. Prueba un año de 1850 y comprueba que se rechaza. Muestra también la constante usándola sin crear ningún objeto (`Automovil.ANIO_PRIMER_AUTOMOVIL`).


### Captura de ejecución

![Ejecución del ejercicio 3](capturas/ejercicio3.png)

---

## Ejercicio 4 – Estudiante

Crea la clase `Estudiante` con los atributos privados `nombre`, `edad` y `nota`.

- Constructor, getters, setters, `toString()` y `mostrarInformacion()`.
- La nota debe estar entre 0 y 10, ambos incluidos. La edad no puede ser negativa.
- Añade una variable estática privada `totalEstudiantes` y un método estático `getTotalEstudiantes()`. El contador solo aumenta cuando el estudiante se crea correctamente (incrementa al final del constructor).

**Clase de prueba:** `TestEstudiante`. Prueba las notas 0, 10, -1 y 10.5. Crea tres estudiantes válidos, intenta crear uno con la nota -1 y muestra el total: debe ser 3.


### Captura de ejecución

![Ejecución del ejercicio 4](capturas/ejercicio4.png)

---

## Ejercicio 5 – Profesor

Crea la clase `Profesor` con los atributos privados `nombre`, `salario` y `departamento`.

- Constructor, getters, setters, `toString()` y `mostrarInformacion()`.
- El salario no puede ser negativo (el 0 sí es válido). `nombre` y `departamento` no pueden estar vacíos.

**Clase de prueba:** `TestProfesor`. Prueba también cambiar el salario a un valor negativo y a 0.


### Captura de ejecución

![Ejecución del ejercicio 5](capturas/ejercicio5.png)

---

## Ejercicio 6 – Referencias y paso de parámetros

Crea la clase `Caja` con un atributo privado `contenido` (`String`), constructor, getter y setter. En la clase de prueba escribe estos métodos estáticos:

- `modificar(Caja c)`: cambia el contenido de la caja que recibe.
- `reasignar(Caja c)`: asigna a `c` una caja nueva (`c = new Caja("nueva")`).
- `incrementar(int n)`: suma 10 a `n`.

**Clase de prueba:** `TestReferencias`.

- Antes de ejecutar, escribe en un comentario qué crees que se mostrará en cada caso.
- Llama a los tres métodos con una caja y un entero, y muestra el valor de la caja y del entero después de cada llamada.
- Crea `Caja a = new Caja("libros"); Caja b = a;`, cambia el contenido a través de `b` y muestra `a`. Explica en un comentario qué ha pasado.
- Declara `Caja c = null;`, llama a `c.getContenido()` y captura la excepción que se produce.
- Añade un comentario que explique por qué `reasignar` no afecta a la variable original aunque `modificar` sí.


### Captura de ejecución

![Ejecución del ejercicio 6](capturas/ejercicio6.png)

---

## Ejercicio 7 – Sobrecarga de métodos

Crea la clase `Impresora` con cuatro métodos sobrecargados llamados `imprimir`:

- `imprimir(int numero)`: muestra `"Entero: …"`.
- `imprimir(double numero)`: muestra `"Decimal: …"`.
- `imprimir(String texto)`: muestra `"Texto: …"`.
- `imprimir(String texto, int veces)`: muestra el texto repetido las veces indicadas.

**Clase de prueba:** `TestImpresora`. Llama a cada versión.

Después añade temporalmente `String imprimir(int numero)` (mismo parámetro que la primera, distinto tipo de retorno), anota en un comentario el error de compilación que aparece y explica por qué el tipo de retorno no basta para distinguir métodos. Borra esa línea.


### Captura de ejecución

![Ejecución del ejercicio 7](capturas/ejercicio7.png)

---

## Ejercicio 8 – equals y hashCode

Los métodos `equals()` y `hashCode()` permiten definir cómo se comparan los objetos.

- `equals()` permite comprobar si dos objetos tienen el mismo contenido.
- `hashCode()` genera un código numérico asociado al objeto. Se utiliza en colecciones como `HashSet`, que evita elementos duplicados, y `HashMap`, que permite almacenar información asociada a una clave.
- Cuando sobrescribimos `equals()`, también debemos sobrescribir `hashCode()`, ya que ambos métodos deben ser coherentes.

Crea la clase `Libro` con los atributos `titulo`, `autor` y `anio`.

- Sobrescribe el método `toString()` para mostrar la información del libro.
- Sobrescribe los métodos `equals()` y `hashCode()`.

**Clase de prueba:** `TestLibro`. En la clase `TestLibro`, realiza las siguientes operaciones:

- Crea dos objetos `Libro` con los mismos datos.
- Compara ambos objetos utilizando `==` y `equals()`.
- Comprueba que `equals(null)` devuelve `false`.
- Comprueba que `equals()` con un objeto de tipo `String` devuelve `false`.
- Comprueba que `libro1.equals(libro1)` devuelve `true`.

**Importante:** Añade comentarios en el código para explicar las diferencias entre `==` y `equals()`, explicando también la utilidad de `hashCode()`.


### Captura de ejecución

![Ejecución del ejercicio 8](capturas/ejercicio8.png)

---

## Ejercicio 9 – Clases internas y anidadas

Crea la clase `Casa` con el atributo privado `direccion`.

- Clase interna no estática `Habitacion`, con `nombre` y un método `imprimir()` que muestre el nombre de la habitación y la dirección de la casa.
- Clase anidada estática pública `Constructora`, con `nombre`.
- En `Main`, crea una habitación con `casa.new Habitacion("Salón")` y una constructora con `new Casa.Constructora("Obras Sur")`, esta última sin crear ninguna casa.
- Anota en un comentario por qué `Habitacion` puede leer `direccion` aunque sea privada y por qué `Constructora` no necesita una casa.


### Captura de ejecución

![Ejecución del ejercicio 9](capturas/ejercicio9.png)

---

## Ejercicio 10 – Constructores y composición

Crea un proyecto `EjercicioComposicion`.

Crea la clase `Procesador` con el atributo privado `nucleos` (debe ser mayor que 0, si no lanza `IllegalArgumentException`) y la clase `Ordenador` con `marca`, `modelo` y un atributo `procesador` de tipo `Procesador`. Un ordenador tiene un procesador; no extiende de él.

- Constructor principal: `Ordenador(String marca, String modelo, int nucleos)`, que crea el `Procesador`.
- Constructor `Ordenador(String marca, String modelo)`, que usa `this(...)` con 4 núcleos por defecto.
- Constructor sin parámetros, que usa `this(...)` con la marca `"Desconocida"` y el modelo `"Desconocido"`.
- `toString()` que muestre la marca, el modelo y los núcleos.

Crea además la clase `Monitor` con un único constructor `Monitor(int pulgadas)`. En `Main`, intenta escribir `new Monitor()`, anota en un comentario el error de compilación y explica por qué ocurre (Java solo crea el constructor por defecto si la clase no define ninguno). Después borra esa línea.

**Clase de prueba:** `Main`. Crea un ordenador con cada constructor y muéstralos.


### Captura de ejecución

![Ejecución del ejercicio 10](capturas/ejercicio10.png)

---

## Ejercicio 11 – Vehiculo, Coche y Moto

Crea la clase `Vehiculo` con los atributos `marca`, `modelo` y `anio` declarados `protected`, y un constructor que los inicialice.

- `Coche` extiende `Vehiculo` y añade `numeroPuertas`.
- `Moto` extiende `Vehiculo` y añade `cilindrada`.
- Cada subclase tiene un constructor que llama a `super(...)`.
- Cada clase tiene su `mostrarInformacion()`; las subclases reutilizan la de la superclase con `super.mostrarInformacion()`.
- En `Vehiculo` añade el método `public final String descripcionCorta()`, que devuelve la marca y el modelo. Intenta sobrescribirlo en `Coche`, anota el error de compilación y explica qué impide `final` en un método. Borra después el intento.

**Clase de prueba:** `TestVehiculo`. Crea un coche y una moto y muestra ambos.


### Captura de ejecución

![Ejecución del ejercicio 11](capturas/ejercicio11.png)

---

## Ejercicio 12 – Empleado, Gerente y Desarrollador

Crea la clase `Empleado` con los atributos privados `nombre`, `salario` y `departamento`, sus getters y un constructor que los inicialice. Como son privados, las subclases solo pueden leerlos mediante los getters.

- `Gerente` extiende `Empleado` y añade `bono`. Añade el método `calcularSalarioTotal()`, que devuelve el salario más el bono.
- `Desarrollador` extiende `Empleado` y añade `lenguajeProgramacion`.
- Cada clase tiene su `mostrarInformacion()`, y las subclases llaman a la de `Empleado` con `super`.

**Clase de prueba:** `TestEmpleado`. Anota en un comentario qué cambiaría en `Gerente` si los atributos de `Empleado` fueran `protected` en lugar de `private`.


### Captura de ejecución

![Ejecución del ejercicio 12](capturas/ejercicio12.png)

---

## Ejercicio 13 – Herencia o composición

Crea el proyecto `HerenciaComposicion`.

Para cada pareja de clases decide si la relación es de herencia (`"es un"`) o de composición (`"tiene un"`) y justifícalo en una frase dentro de un comentario:

1. `Gato` y `Animal`.
2. `Biblioteca` y `Libro`.
3. `Gerente` y `Empleado`.
4. `Bicicleta` y `Rueda`.
5. `Estudiante` y `Asignatura`.

Implementa después las dos composiciones siguientes:

- `Bicicleta` con `marca` y dos atributos de tipo `Rueda` (delantera y trasera). `Rueda` tiene `diametro`, mayor que 0.
- `Biblioteca` con `nombre` y un array de 5 `Libro` (con `titulo`). Métodos `agregarLibro(Libro)`, que devuelve `false` si el array está lleno, y `mostrarLibros()`.

**Clase de prueba:** `Main`, con una bicicleta y una biblioteca a la que se intenta añadir un sexto libro.


### Captura de ejecución

![Ejecución del ejercicio 13](capturas/ejercicio13.png)

---

## Ejercicio 14 – Producto, Electronico y Alimento

Crea la clase `Producto` con los atributos `nombre`, `precio` y `cantidad`, y un constructor que los inicialice. El precio y la cantidad no pueden ser negativos (`IllegalArgumentException`). Añade el método `calcularValorTotal()`, que devuelve precio por cantidad.

- `Electronico` extiende `Producto` y añade `garantia` (meses, tipo `int`, no negativa).
- `Alimento` extiende `Producto` y añade `fechaCaducidad` (tipo `LocalDate`, no nula).
- Cada clase tiene su `mostrarInformacion()`.

**Pista de API:** `LocalDate.of(2026, 12, 31)` crea una fecha.

**Clase de prueba:** `TestProducto`. Crea un electrónico y un alimento, y comprueba que un precio negativo se rechaza.


### Captura de ejecución

![Ejecución del ejercicio 14](capturas/ejercicio14.png)

---

## Ejercicio 15 – Cuenta, CuentaAhorros y CuentaCorriente

Crea la clase `Cuenta` con los atributos `numeroCuenta`, `saldo` y `titular`, un constructor, `ingresar(double)` y `retirar(double)`. En `Cuenta`, ingresar o retirar una cantidad menor o igual que 0, o retirar más que el saldo, lanza `IllegalArgumentException`.

- `CuentaAhorros` añade `interes`, un porcentaje anual, y el método `aplicarInteres()`, que suma `saldo * interes / 100` al saldo.
- `CuentaCorriente` añade `sobregiro`, el importe máximo en negativo que se permite (con un sobregiro de 500, el saldo puede bajar hasta -500), y sobrescribe `retirar` para que el saldo pueda bajar hasta `-sobregiro`.
- Cada clase tiene su `mostrarInformacion()`.

**Clase de prueba:** `TestCuenta`. Comprueba estos resultados:

| Prueba | Resultado esperado |
|---|---|
| `CuentaAhorros` con saldo 1000 e interés 3, tras `aplicarInteres()` | saldo 1030.0 |
| `CuentaCorriente` con saldo 1000 y sobregiro 500, retirar 1200 | saldo -200.0 |
| Esa misma cuenta, retirar 400 más se rechaza (llegaría a -600) | Rechazado |
| `Cuenta` con saldo 100, retirar 150 | `IllegalArgumentException` |


### Captura de ejecución

![Ejecución del ejercicio 15](capturas/ejercicio15.png)

---

## Ejercicio 16 – Instrumento y polimorfismo

Crea la clase `Instrumento` con el atributo `nombre`, un constructor y el método `tocar()`.

- `Guitarra` y `Bateria` extienden `Instrumento` y sobrescriben `tocar()` con `@Override`.
- `Bateria` tiene además un método propio `golpearPlatillo()`.
- Crea un array de tipo `Instrumento` con una `Guitarra`, una `Bateria` y un `Instrumento` genérico, y llama a `tocar()` en cada elemento.
- En el mismo recorrido, usa `instanceof` y casting (o pattern matching) para llamar a `golpearPlatillo()` solo en las baterías.
- Intenta llamar a `golpearPlatillo()` directamente sobre un elemento del array sin casting, anota el error de compilación y explica en un comentario por qué el compilador no lo permite. Borra después la línea.
- Escribe un método estático `presentar(Instrumento i)` y úsalo con los elementos de un `ArrayList<Instrumento>`.
- Convierte una `Guitarra` guardada en una variable `Instrumento` a `Bateria` con un casting directo y captura la `ClassCastException` que se produce.

**Clase de prueba:** `TestInstrumento`.


### Captura de ejecución

![Ejecución del ejercicio 16](capturas/ejercicio16.png)

---

## Ejercicio 17 – Suscripcion abstracta

Crea la clase abstracta `Suscripcion` con el atributo `nombreUsuario`, un constructor, el método abstracto `calcularCuotaMensual()` y el método concreto `mostrarUsuario()`.

- `SuscripcionFija` tiene `cuotaMensual`, y `calcularCuotaMensual()` la devuelve.
- `SuscripcionPorUso` tiene `gigasConsumidos` y `precioPorGiga`, y `calcularCuotaMensual()` devuelve su producto.
- Los importes y los gigas no pueden ser negativos.
- En `Main`, intenta escribir `new Suscripcion("x")`, anota el error de compilación y borra la línea.

**Clase de prueba:** `MainSuscripcion`, con un array `Suscripcion[]` y un bucle que muestre el usuario y la cuota de cada una, y al final la suma de todas las cuotas.


### Captura de ejecución

![Ejecución del ejercicio 17](capturas/ejercicio17.png)

---

## Ejercicio 18 – Volador

Crea la interfaz `Volador` con estos miembros:

- Constante `ALTURA_MAXIMA_METROS = 12000`.
- Método abstracto `volar()`.
- Método `default` `aterrizar()`.
- Método `default` `despegar()`, que llama a un método `private` `anunciar(String mensaje)` de la propia interfaz para mostrar su texto con un formato común.
- Método `static` `descripcion()`, que devuelve un texto que explique qué es un `Volador`.

`Ave` y `Avion` implementan `Volador` y sobrescriben `volar()` con un mensaje propio. `Ave` usa el `aterrizar()` por defecto. `Avion` lo sobrescribe con un mensaje propio.

**Clase de prueba:** `MainVolador`, con un array `Volador[]`. Para cada elemento llama a `despegar()`, `volar()` y `aterrizar()`. Muestra además `Volador.descripcion()` y la constante.


### Captura de ejecución

![Ejecución del ejercicio 18](capturas/ejercicio18.png)

---

## Ejercicio 19 – Comparable

Crea un proyecto `MainComparable`.

Crea la clase `Corredor` con `nombre` y `tiempoSegundos` (tipo `double`), que implemente `Comparable<Corredor>`.

- `compareTo` ordena por tiempo de menor a mayor, con `Double.compare` (gana el más rápido).
- En `MainComparable`, crea un array de 5 corredores, ordénalo con `Arrays.sort` y muéstralo con `Arrays.toString`.
- Cambia `compareTo` para ordenar de mayor a menor tiempo y comprueba el resultado.
- Cambia `compareTo` para ordenar alfabéticamente por nombre (usa el `compareTo` de `String`) y comprueba el resultado.


### Captura de ejecución

![Ejecución del ejercicio 19](capturas/ejercicio19.png)

---

## Ejercicio 20 – Interfaces que extienden interfaces

Crea un proyecto `InterfacesExtendidas`.

**Parte A.** Crea las interfaces `Reproducible` (con `reproducir()`) y `Grabable` (con `grabar()`), y la interfaz `Multimedia`, que extiende ambas.

- `Cancion` implementa `Multimedia`.
- En `InterfacesExtendidas`, usa una misma instancia de `Cancion` a través de una variable `Reproducible`, otra `Grabable` y otra `Multimedia`.
- Anota en un comentario qué métodos puedes llamar con cada variable y por qué.

**Parte B.** Crea las interfaces `Wifi` y `Bluetooth`, ambas con un método `default` `conectar()`.

- La clase `Telefono` implementa las dos y resuelve el conflicto sobrescribiendo `conectar()`.
- Desde `Telefono`, llama a la versión de `Wifi` con `Wifi.super.conectar()` y muestra después un mensaje propio.
- Anota qué error da el compilador si quitas la sobrescritura de `Telefono`.


### Captura de ejecución

![Ejecución del ejercicio 20](capturas/ejercicio20.png)

---

## Ejercicio 21 – Combinar extends e implements

Crea la clase abstracta `Deportista` con el atributo `nombre`, un constructor y el método abstracto `double calcularPuntuacion()`. Crea también la interfaz `Exportable` con el método `String exportar()`.

- `Futbolista` extiende `Deportista` e implementa `Comparable<Futbolista>` y `Exportable`. Tiene el atributo `goles` (`int`). Su puntuación es `goles * 3` y se ordena de más a menos goles (usa `Integer.compare`).
- `Ciclista` extiende `Deportista` e implementa `Exportable`. Tiene el atributo `kilometros` (`double`). Su puntuación es `kilometros / 10`.
- `exportar()` devuelve el nombre y la puntuación separados por `;`, por ejemplo `Lucía;36.0`.
- En la declaración de cada clase, `extends` va antes que `implements`.
- Los goles y los kilómetros no pueden ser negativos (`IllegalArgumentException`).

**Clase de prueba:** `MainDeportista`.

1. Crea un array de tres `Futbolista`, ordénalo con `Arrays.sort` y muéstralo con `Arrays.toString` (redefine `toString()` para que sea legible).
2. Crea un array `Exportable[]` que mezcle futbolistas y ciclistas, y recórrelo mostrando `exportar()`.
3. Comprueba estos resultados:

| Deportista | Dato | `exportar()` |
|---|---|---|
| Futbolista | Lucía, 12 goles | `Lucía;36.0` |
| Ciclista | Pablo, 250.0 km | `Pablo;25.0` |


### Captura de ejecución

![Ejecución del ejercicio 21](capturas/ejercicio21.png)

---

## Ejercicio 22 – Tratamiento de excepciones y try-with-resources

Desarrolla el programa `EjemploExcepciones.java` para practicar el tratamiento de excepciones mediante los bloques `try`, `catch` y `finally`, la captura múltiple de excepciones y el orden de los bloques `catch`.

**Parte A. Lectura por teclado**

Solicita un número entero mediante `Scanner`.

- Convierte el texto con `Integer.parseInt()`.
- Si no es un entero, captura `NumberFormatException`, muestra un error y vuelve a pedir el dato.
- Utiliza `finally` para mostrar `«Fin de la lectura»` en cada intento.
- Cuando el dato sea correcto, muestra el número y termina.
- Añade un comentario indicando cuántas veces se ejecuta `finally` si hay dos errores antes de acertar.

**Parte B. Captura múltiple (multi-catch)**

Utiliza el número introducido como índice de un array de cinco posiciones.

- Captura `NumberFormatException` y `ArrayIndexOutOfBoundsException` en un único bloque `catch`.
- Muestra un mensaje indicando que el dato no es válido.
- Comprueba los siguientes casos:

| Entrada | Resultado esperado |
|---|---|
| `abc` | Error de formato numérico. |
| `7` | Índice fuera de los límites del array. |
| `2` | Acceso correcto al array. |

**Parte C. Orden de los bloques catch**

- Escribe un `try-catch` con `catch (Exception e)` seguido de `catch (NumberFormatException e)`.
- Intenta compilarlo y anota en un comentario el error obtenido.
- Invierte el orden de los bloques y comprueba que compila.
- Explica en un comentario por qué las excepciones específicas deben ir antes que las generales.


### Captura de ejecución

![Ejecución del ejercicio 22](capturas/ejercicio22.png)

---

## Ejercicio 23 – Calculadora y OperacionNoValidaException

Crea la excepción `OperacionNoValidaException`, comprobada (hereda de `Exception`), y la clase `Calculadora` con el método `int calcular(int a, int b, String operacion) throws OperacionNoValidaException`.

- Las operaciones permitidas son `suma`, `resta`, `multiplicacion` y `division`.
- Cualquier otra operación lanza `OperacionNoValidaException`.
- Dividir entre cero produce `ArithmeticException`.

**Clase de prueba:** `TestCalculadora`. Prueba al menos una operación de cada tipo, una operación inexistente y una división entre cero. Anota en comentarios las respuestas a estas preguntas:

- ¿Por qué `OperacionNoValidaException` hereda de `Exception` y no de `RuntimeException`?
- ¿Por qué el compilador obliga a capturarla o declararla?
- ¿Por qué no hace falta declarar `ArithmeticException` con `throws`?
- ¿Qué diferencia hay entre `throw` y `throws`?


### Captura de ejecución

![Ejecución del ejercicio 23](capturas/ejercicio23.png)

---

## Ejercicio 24 – Articulo y PrecioInvalidoException

Crea la excepción `PrecioInvalidoException`, no comprobada (hereda de `RuntimeException`), y la clase `Articulo` con los atributos privados `nombre` y `precio`.

- `actualizarPrecio(double nuevoPrecio)` lanza `PrecioInvalidoException` si el precio es negativo.
- El precio cero está permitido.
- Si el precio es correcto, actualiza el atributo.

**Clase de prueba:** `MainArticulo`. Realiza estas pruebas:

- Actualiza el precio a un valor positivo.
- Actualiza el precio a cero.
- Intenta actualizarlo a un valor negativo, captura la excepción y muestra su mensaje.
- Comprueba que el compilador no obliga a usar `try-catch` ni `throws`.

Anota en comentarios las respuestas a estas preguntas:

- ¿Por qué `PrecioInvalidoException` hereda de `RuntimeException`?
- ¿Qué diferencia hay con `OperacionNoValidaException`?
- ¿Cuándo conviene una excepción comprobada en lugar de una no comprobada?
- ¿Por qué validar el precio dentro de `actualizarPrecio()` y no solo en la clase de prueba?


### Captura de ejecución

![Ejecución del ejercicio 24](capturas/ejercicio24.png)

---

## Ejercicio 25 – Excepciones encadenadas

Crea la excepción comprobada `ConfiguracionException` (hereda de `Exception`) con dos constructores: `(String mensaje)` y `(String mensaje, Throwable causa)`, ambos llamando a `super`. Crea la clase `Configuracion` con el método estático `int leerPuerto(String texto) throws ConfiguracionException`.

- Convierte el texto con `Integer.parseInt()`.
- Si no es un entero, captura `NumberFormatException` y lanza `ConfiguracionException` con el mensaje `«Puerto no válido: ...»`, conservando la excepción original como causa.
- Si está fuera del rango 1-65535, lanza `ConfiguracionException` sin causa.
- Si es correcto, devuelve el puerto.

**Clase de prueba:** `MainConfiguracion`. Prueba estos casos:

| Texto | Resultado esperado |
|---|---|
| `"8080"` | Devuelve 8080 |
| `"abc"` | Lanza `ConfiguracionException` con `NumberFormatException` como causa |
| `"70000"` | Lanza `ConfiguracionException` sin causa |

Cuando se produzca una excepción, muestra el mensaje con `getMessage()`, la causa con `getCause()` y su tipo si existe. Anota en comentarios las respuestas a estas preguntas:

- ¿Qué es una excepción encadenada?
- ¿Para qué sirve `getCause()`?
- ¿Qué información perderíamos si lanzásemos una nueva excepción sin conservar la causa?
- ¿Por qué `ConfiguracionException` es comprobada?


### Captura de ejecución

![Ejecución del ejercicio 25](capturas/ejercicio25.png)

---


