# Conversor de unidades

Ejercicio 2 de la actividad práctica de Git y GitHub. Aplicación de consola en Java.

## Ejecución

Con un JDK 17 o posterior, desde la raíz del proyecto:

```text
javac -encoding UTF-8 -d build src/Conversor.java
java -cp build Conversor
```

Selecciona una opción, introduce el valor con punto o coma decimal y pulsa 0 para salir desde el menú. Los resultados se muestran con seis decimales.

| Opción | Conversión | Rama |
| --- | --- | --- |
| 1 | Kilómetros a millas | `feature/km-a-millas` |
| 2 | Celsius a Fahrenheit | `feature/celsius-fahrenheit` |
| 3 | Kilogramos a libras | `feature/kg-libras` |
| 4 | Centímetros a pulgadas | `feature/cm-pulgadas` |

## Integrante y roles

**Integrante:** Diego Andrade Gomez.

Entrega individual. Una sola persona asume la integración y las cuatro funciones de desarrollo. En esta modalidad quedan pendientes los requisitos de incorporar tres colaboradores, revisar y comentar el trabajo entre compañeros, aprobar cada Pull Request con otra cuenta y probar los cambios desde los clones de otros integrantes. Exigir una aprobación externa impediría completar el flujo individual.

## Evidencias

- [PR #1 — `feature/km-a-millas`](https://github.com/diegogomez74123-ux/conversor-de-unidades/pull/1) · Merge `67ae2de`.
- [PR #2 — `feature/celsius-fahrenheit`](https://github.com/diegogomez74123-ux/conversor-de-unidades/pull/2) · Merge `efa10fe`.
- [PR #3 — `feature/kg-libras`](https://github.com/diegogomez74123-ux/conversor-de-unidades/pull/3) · Merge `443ebcb`.
- [PR #4 — `feature/cm-pulgadas`](https://github.com/diegogomez74123-ux/conversor-de-unidades/pull/4) · Merge `16a184c`.

Los cuatro Pull Requests se integraron en `main`. Las pruebas de consola cubren las cuatro conversiones, la coma decimal y las entradas inválidas.
