# Proyecto: Gestor de Tareas

**Leandro Trista DAW 2**

**Repositorio de GitHub:** [Gestor de Tareas](https://github.com/leotris02/Gestor-de-Tareas)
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

Primero añadí pruebas de consola sobre el proyecto original. Después separé las refactorizaciones y las nuevas funcionalidades en distintos commits. Comprobé el comportamiento con las pruebas de regresión y añadí pruebas unitarias del dominio y pruebas de aceptación con JUnit. Consulté el historial con `git log --oneline`.

## Ejecución y pruebas

Abrí el proyecto en IntelliJ IDEA y ejecuté el método `main` de `TaskList`. Para ejecutar las pruebas desde la terminal, también puedo utilizar Maven:

```bash
mvn test
```

También se puede ejecutar `python verify.py` con Python 3 y JDK 9 o superior. Esta alternativa compila el código para Java 8 y ejecuta siete casos externos de consola y un caso que ejecuta siete comprobaciones Java (cuatro de aceptación y tres unitarias). Las pruebas Java se reutilizan en `ApplicationTest` y `DomainTest` mediante JUnit 4.

**Verificación realizada:** ejecuté las pruebas desde IntelliJ IDEA y obtuve 7 pruebas superadas: 4 de aceptación y 3 unitarias. No he comprobado por separado la ejecución del comando `mvn test`.

## Comprobaciones y capturas

### 1. Pruebas automatizadas

Ejecuté todas las pruebas desde IntelliJ IDEA. Comprobé que las cuatro pruebas de aceptación y las tres pruebas unitarias terminaron correctamente.

![Siete pruebas superadas](capturas/01-pruebas.png)

### 2. Creación de proyectos y tareas

Creé los proyectos Instituto y Personal, añadí tres tareas y utilicé `view by project` para comprobar que aparecían agrupadas correctamente con sus identificadores automáticos.

![Proyectos y tareas](capturas/02-proyectos.png)

### 3. Fechas límite y tareas del día

Asigné fechas límite a las tareas 1 y 2 mediante `deadline`. Después ejecuté `today` y comprobé que solo aparecía la tarea pendiente con fecha límite del 3 de diciembre de 2026, que era el día de la prueba.

![Fechas límite y tareas del día](capturas/03-plazos.png)

### 4. Identificadores personalizados

Creé dos tareas con los identificadores DAW01 y P01 utilizando `add task-id`. Marqué DAW01 como completada con `check DAW01` y comprobé que aparecía marcada en la vista por proyecto.

![Identificadores personalizados](capturas/04-identificadores.png)

### 5. Eliminación de tareas

Ejecuté `delete P01` y volví a consultar los proyectos. Comprobé que la tarea Organizar escritorio ya no aparecía y que las demás se mantenían.

![Eliminación de una tarea](capturas/05-eliminacion.png)

### 6. Vistas y agrupación

Utilicé `view by date` para consultar las tareas agrupadas por su fecha de creación y `view by deadline` para agruparlas por fecha límite. Comprobé que las tareas sin plazo aparecían al final. La vista por proyecto se puede comprobar en las capturas anteriores.

![Vistas por fecha y plazo](capturas/06-vistas.png)

### 7. Historial de commits

Ejecuté `git status` y `git log --oneline` desde la terminal. Comprobé que no había cambios pendientes y que aparecían los 14 commits correspondientes al proyecto inicial, las pruebas, las refactorizaciones, las funcionalidades y la documentación inicial. Después incorporé estas capturas en un commit adicional.

![Historial de commits anterior a las capturas](capturas/07-historial.png)

## Conclusión

He incorporado las cinco funcionalidades solicitadas manteniendo el funcionamiento original. He separado la lógica de las tareas de la consola y he utilizado objetos de valor para representar los datos del dominio. Con las pruebas automatizadas y las comprobaciones manuales he verificado el comportamiento de la aplicación.
