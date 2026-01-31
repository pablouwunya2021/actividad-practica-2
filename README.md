# Simple Java Lexer

Este proyecto implementa un analizador léxico simple para código Java sin utilizar autómatas ni expresiones regulares.

## Requisitos
- Java 8 o superior

## Archivos
- SimpleLexer.java : Código fuente del analizador léxico

## Cómo usar

1. Abrir una terminal
2. Compilar el programa:
   javac SimpleLexer.java
3. Ejecutar el programa:
   java SimpleLexer

## Qué hace el programa

- Lee un fragmento de código Java
- Genera una lista secuencial de tokens
- Muestra el tipo, lexema, línea y columna de cada token
- Construye una tabla de símbolos con los identificadores encontrados

## Notas
- El scanner trabaja carácter por carácter
- No se utilizan expresiones regulares
- No se utilizan autómatas
- El código es educativo y simplificado
