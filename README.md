# ComedorUNH

Sistema de control de comedor universitario desarrollado en Java.

## Funcionalidades
- Registro y búsqueda de estudiantes.
- Gestión de la cola de atención.
- Atención y deshacer la última atención.
- Reporte diario.
- Persistencia mediante archivos y NeoDatis.

## Estructura
- `ComedorUNH/src/`: código fuente Java.
- `ComedorUNH/test/`: pruebas.
- `ComedorUNH/lib/`: biblioteca NeoDatis utilizada por el proyecto.
- `ComedorApp/`: JAR ejecutable y lanzador para Windows.
- `doc/`: documentación generada.

## Ejecutar la aplicación empaquetada
1. Instalar un JDK/JRE compatible con Java 25.
2. En Windows, abrir `ComedorApp`.
3. Ejecutar `Ejecutar.bat`.

El archivo `Ejecutar.bat` usa `java` desde el PATH de Windows. Si el equipo tiene una versión anterior, se debe instalar/configurar Java 25 antes de ejecutar.

## Abrir el proyecto en Eclipse
1. Abrir Eclipse.
2. Seleccionar `File > Import > Existing Projects into Workspace`.
3. Elegir la carpeta raíz de este repositorio (la que contiene `.project`).
4. Finalizar la importación.

## Nota sobre los datos
Los archivos locales de base de datos (`*.dat` y `*.neodatis`) no se incluyen para evitar publicar registros de prueba o datos personales. La aplicación puede crear sus archivos de datos localmente al ejecutarse.
