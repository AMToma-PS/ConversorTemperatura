# Ejercicio: Conversor de temperatura con integración continua

## Objetivo

1. Crear un workflow de GitHub Actions que, en cada `push`:
   - compile el proyecto Java,
   - ejecute `ConversorTemperaturaTest`,
   - ejecute `Main`.
2. Comprobar en la pestaña **Actions** que el test falla.
3. Encontrar el fallo del código, corregirlo y hacer `push` hasta que todo salga en verde.

## Archivos

| Archivo | Descripción |
|---|---|
| `ConversorTemperatura.java` | Clase con `celsiusAFahrenheit()` y `fahrenheitACelsius()` |
| `ConversorTemperaturaTest.java` | Test con `assert` |
| `Main.java` | Programa principal que muestra las conversiones |

El workflow (`.github/workflows/...`) lo tienes que crear tú.
