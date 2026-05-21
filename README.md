# Resumen
Este proyecto consiste en una aplicación de consola en Java diseñada para realizar análisis estadísticos básicos sobre archivos de texto. El objetivo principal del ejercicio es aprender a determinar el volumen de un archivo calculando de forma secuencial el número total de líneas de texto que contiene mediante la API Scanner.

## Características
Escaner de Estructura Lineal: Utiliza el método .hasNextLine() en combinación con .nextLine() para avanzar el cursor de lectura del archivo, simulando un recorrido secuencial clásico.

Métrica de Control Primaria: Implementa un acumulador iterativo simple (contador++) para registrar cada iteración del bucle, traduciendo el ciclo de lectura en la cantidad de líneas físicas del documento.

Control de Excepciones Comprobadas: Captura explícitamente FileNotFoundException para dar una respuesta controlada y elegante por consola en caso de que el archivo no exista en la ruta especificada.
