# Evaluación Final Transversal – Llanquihue Tour

## Autor del proyecto

* **Nombre completo:** Christian Neupert
* **Sección:** \[Completar]
* **Carrera:** Ingeniería en Informática
* **Sede:** Online

## Descripción general del sistema

Prototipo Java para registrar y consultar clientes, empleados, guías turísticos, vehículos y colaboradores externos de Llanquihue Tour. Integra encapsulamiento, composición, herencia, interfaces, polimorfismo, colecciones y validaciones mediante excepciones personalizadas. Utiliza Swing y archivos de texto UTF-8. Los registros nuevos se mantienen en memoria durante la sesión; la gestión de reservas e itinerarios queda fuera del alcance de esta versión.

## Estructura general del proyecto

```text
src/main/java/
├── app/        Main
├── model/      Entidades e interfaz Registrable
├── data/       GestorEntidades
├── service/    CargadorEntidades
├── util/       Validaciones
├── exception/  DatoInvalidoException
└── ui/         VentanaPrincipal
datos/          Cuatro archivos .txt
pruebas/        PruebaSistema.java
pom.xml
```

## Clases principales y sus funciones

|Clase|Función|
|-|-|
|Persona|Datos comunes y composición con Dirección|
|Direccion|Calle, número, comuna y región|
|Cliente|Especialización de Persona|
|Empleado|Cargo y sueldo|
|GuiaTuristico|Idioma de atención|
|ColaboradorExterno|Servicio ofrecido|
|Vehiculo|Patente, modelo y capacidad|
|Registrable|Contrato común para mostrar datos|
|GestorEntidades|Colección polimórfica, registro, búsqueda, filtro y resumen mediante instanceof|
|CargadorEntidades|Lectura de archivos de texto y conversión a objetos|
|Validaciones|Validación de texto y RUT mediante módulo 11|
|DatoInvalidoException|Excepción personalizada|
|VentanaPrincipal|Formularios y consultas Swing|
|Main|Carga inicial y ejecución|

## Instrucciones para clonar y ejecutar el proyecto

1. Copiar la URL del repositorio desde Code en GitHub y ejecutar `git clone URL\_DEL\_REPOSITORIO`, o descargar el ZIP.
2. Abrir la carpeta que contiene `pom.xml` en Apache NetBeans mediante File > Open Project.
3. Utilizar JDK 17 o superior. Mantener la carpeta `datos` junto a `pom.xml`.
4. Ejecutar Run Project (F6), con `app.Main` como clase principal.
5. Registrar entidades, mostrar registros, buscar por RUT o filtrar por nombre.

## Datos de prueba

Se cargan siete entidades. Los avisos de RUT duplicado y sueldo negativo son intencionales. Los RUT de ejemplo se ajustaron al dígito verificador correcto. Para buscar a Ana utilizar `12.345.678-5`. Para probar el registro de un vehículo utilizar patente `XYZT25`, modelo `Sprinter` y capacidad `16`; el total de plazas pasa de 12 a 28. Los archivos usan punto y coma como separador.

## Pruebas funcionales realizadas

Las pruebas manuales se realizaron en Apache NetBeans utilizando la interfaz gráfica Swing. Se inició con siete registros y se incorporaron cinco entidades adicionales.

|Prueba|Resultado observado|Estado|
|-|-|-|
|Registrar cliente|Total de registros: 8|Aprobada|
|Registrar empleado|Total de registros: 9|Aprobada|
|Registrar guía turístico|Total: 10; guías: 2|Aprobada|
|Registrar vehículo|Total: 11; plazas: 28|Aprobada|
|Registrar colaborador externo|Total: 12; colaboradores: 2|Aprobada|
|Buscar por RUT|Se recuperó el registro de Felipe Contreras|Aprobada|
|Filtrar por nombre|Se obtuvo una coincidencia correspondiente a Felipe Contreras|Aprobada|
|Mostrar registros|Se recuperó el listado general con 12 registros|Aprobada|
|Validar RUT incorrecto|Se mostró un mensaje de error por dígito verificador inválido|Aprobada|

### Resumen de la sesión de pruebas

|Indicador|Inicial|Final|
|-|-:|-:|
|Total de registros|7|12|
|Guías turísticos|1|2|
|Plazas de transporte|12|28|
|Colaboradores externos|1|2|

Las ocho funciones principales de la interfaz gráfica respondieron según lo esperado durante las pruebas realizadas. La búsqueda y el filtrado no alteraron el total de registros. Los datos incorporados durante las pruebas corresponden a la sesión de ejecución y no implican una modificación permanente de los archivos de origen.

## Ejecutar el JAR

Seleccionar Clean and Build y ejecutar desde la carpeta del proyecto:

```bash
java -jar target/LlanquihueTour\_EFT-1.0-SNAPSHOT.jar
```

Agregar `--consola` para ejecutar sin interfaz gráfica.

