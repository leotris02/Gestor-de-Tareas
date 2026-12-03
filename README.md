# Proyecto: Gestor de Tareas

**Grupo:** DAW 2

## Objetivo

He partido del proyecto de consola proporcionado por el profesor. He separado la gestión de las tareas de la entrada y salida por consola y he incorporado las cinco funcionalidades solicitadas.

## Modelo de dominio

- `Task`: representa una tarea y gestiona su estado y su fecha límite.
- `Project`: contiene las tareas de un proyecto y controla su incorporación y eliminación.
- `TaskBoard`: gestiona los proyectos, la búsqueda y la asignación de identificadores.
- `TaskId`, `Description`, `ProjectName` y `TaskDate`: encapsulan los valores utilizados en el negocio. `TaskId` valida el formato y `TaskDate` permite comparar fechas.
- `Status` y `DeadlineMatch`: representan estados y resultados del dominio mediante enumeraciones.

Las colecciones se mantienen privadas. Los métodos del dominio reciben y devuelven objetos propios, salvo los contratos estándar de Java (`equals`, `hashCode`, `toString` y `compareTo`), utilizados para igualdad, orden y presentación. Los visitantes permiten recorrer las tareas sin devolver listas. Las operaciones que cambian el estado son métodos `void` y las consultas no modifican las tareas.

## Infraestructura y diseño

`TaskList` interpreta los comandos y transforma los textos de consola en objetos del dominio. `ProjectView` y `DateView` gestionan la presentación, a través de `TaskView`. Para incorporar nuevas vistas se puede implementar esta interfaz y registrar la nueva opción en la consola. `CalendarSource` permite obtener la fecha sin depender directamente del reloj del sistema en el dominio; `SystemCalendar` es su implementación real. En las pruebas se utiliza una fecha fija.

He mantenido el paquete original para no cambiar innecesariamente la configuración del profesor. La separación es por responsabilidades y clases, no por módulos físicos. Los errores del dominio se comunican mediante excepciones y se presentan desde la consola.

## Comandos

| Comando | Función |
|---|---|
| `add project clase` | Crear un proyecto. |
| `add task clase Estudiar Java` | Crear una tarea con ID automático. |
| `add task-id clase A1 Preparar examen` | Crear una tarea con ID personalizado. |
| `deadline A1 2026-12-04` | Asignar o actualizar el plazo. |
| `today` | Mostrar tareas pendientes con plazo de hoy. |
| `check A1` / `uncheck A1` | Marcar o desmarcar una tarea. |
| `delete A1` | Eliminar una tarea. |
| `view by project` | Mostrar tareas agrupadas por proyecto. |
| `view by date` | Agrupar por fecha de creación. |
| `view by deadline` | Agrupar por fecha límite, sin plazo al final. |
| `help` / `quit` | Consultar ayuda / salir. |

He mantenido `show` como alias de compatibilidad para la vista por proyecto. Los IDs personalizados distinguen mayúsculas de minúsculas, deben ser únicos entre las tareas existentes y solo admiten letras ASCII y números. La sintaxis `add task-id` evita confundir la descripción con un ID y conserva el comando original. Las fechas utilizan el formato ISO `YYYY-MM-DD`; la agrupación es ascendente. Los datos se mantienen en memoria, igual que en el proyecto inicial.

## Proceso de trabajo

Primero se añadieron pruebas de consola sobre el proyecto original. Después se realizaron commits separados para refactorizaciones y funcionalidades. Las pruebas de regresión se ejecutaron después de cada cambio. Al final se añadieron pruebas unitarias del dominio y pruebas de aceptación Java reutilizables desde JUnit. El historial puede consultarse con `git log --oneline`.

## Ejecución y pruebas

Abrir `pom.xml` como proyecto Maven en IntelliJ IDEA y ejecutar el método `main` de `TaskList`. Desde la terminal, con Maven instalado:

```bash
mvn test
```

También se puede ejecutar `python verify.py` con Python 3 y JDK 9 o superior. Esta alternativa compila el código para Java 8 y ejecuta siete casos externos de consola y un caso que ejecuta siete comprobaciones Java (cuatro de aceptación y tres unitarias). Las pruebas Java se reutilizan en `ApplicationTest` y `DomainTest` mediante JUnit 4.

**Verificación realizada:** las ocho pruebas del verificador independiente pasan, incluidas las siete comprobaciones Java internas. Maven/JUnit no se ejecutó directamente en el entorno de preparación porque Maven no estaba instalado; queda comprobar `mvn test` en el equipo de entrega.

## Evidencias opcionales

Pendiente de añadir capturas reales de IntelliJ IDEA si se desean incluir.
