# Geometría ASCII en Java

Colección de programas escritos en Java que dibujan figuras geométricas y formas decorativas utilizando caracteres ASCII en la consola.

## Figuras disponibles

| Archivo | Descripción | Entrada solicitada |
|---|---|---|
| `Circulo.java` | Dibuja un círculo relleno con `?` | Radio |
| `Conicas.java` | Menú interactivo para dibujar circunferencias, elipses, parábolas e hipérbolas | Medida y carácter |
| `Corazon.java` | Dibuja un corazón mediante círculos y un triángulo | Altura |
| `Estrella.java` | Dibuja una estrella usando coordenadas y comprobaciones geométricas | Altura |

## Requisitos

- Java JDK 8 o superior
- Una terminal o consola compatible con texto

Comprueba tu instalación:

```bash
java -version
javac -version
```

## Uso

Clona el repositorio:

```bash
git clone https://github.com/seiroro24-gif/Geometria-ASCII-Java.git
cd Geometria-ASCII-Java
```

Compila y ejecuta la figura que quieras:

### Círculo

```bash
javac Circulo.java
java Circulo
```

Después, introduce el radio solicitado.

### Figuras cónicas

```bash
javac Conicas.java
java Conicas
```

Selecciona una opción del menú:

1. Circunferencia
2. Elipse
3. Parábola
4. Hipérbola
5. Salir

También deberás indicar un tamaño entre `20` y `50` y un carácter no alfanumérico para representar la figura.

### Corazón

```bash
javac Corazon.java
java Corazon
```

Introduce la altura que quieras utilizar para el dibujo.

### Estrella

```bash
javac Estrella.java
java Estrella
```

Introduce la altura que quieras utilizar para el dibujo.

## Ejemplo

Al ejecutar `Circulo`, puede aparecer una forma similar a esta:

```text
      ???????
   ?????????????
 ?????????????????
 ?????????????????
   ?????????????
      ???????
```

> La apariencia exacta depende del radio introducido y de la fuente utilizada por la terminal.

## Compilar todos los programas

Desde la raíz del repositorio:

```bash
javac *.java
```

## Licencia

Este proyecto no incluye actualmente un archivo de licencia.
