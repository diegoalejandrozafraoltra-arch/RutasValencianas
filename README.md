# Gestión de Excursiones con JPA / Hibernate

Aplicación de consola en Java que implementa la persistencia y consulta de entidades utilizando **Jakarta Persistence (JPA)** e **Hibernate**, empleando objetos embebidos (`@Embeddable`), gestión programática de transacciones y consultas **JPQL**.

## Estructura del Proyecto

* `org.example.Excursion`: Entidad principal (`@Entity`) mapeada a la tabla `excursiones`. Incluye identificador autogenerado, nombre, duración en horas, precio, dificultad y un punto de encuentro embebido.
* `org.example.PuntoEncuentro`: Clase de valor (`@Embeddable`) integrada dentro de `Excursion` que almacena la dirección, localidad y código postal.
* `org.example.Main`: Clase ejecutable que inicializa el directorio de la base de datos, gestiona el ciclo de vida del `EntityManager` y ejecuta las operaciones CRUD y consultas.

## Funcionalidades Implementadas

1. **Inicialización y Persistencia:** Creación del directorio `/bd` e inserción de 4 excursiones iniciales en la base de datos.
2. **Gestión del Contexto de Persistencia (`em.clear()`):** Limpieza de la caché de primer nivel para forzar la recuperación real de entidades desde la base de datos.
3. **Búsqueda y Actualización:** Localización de una excursión por nombre mediante JPQL, recuperación por clave primaria (`em.find`), modificación de su precio y sincronización con la base de datos.
4. **Consultas JPQL:**
   * Listado de excursiones ordenadas por precio de forma descendente (`ORDER BY e.precio DESC`).
   * Filtrado de excursiones con precio igual o superior a 50 € utilizando parámetros nombrados (`:precioMinimo`).
   * Filtrado por atributo de la clase embebida (`e.puntoEncuentro.localidad = :localidad`) con ordenación alfabética por nombre.

## Requisitos Técnicos

* **Java:** JDK 17 o superior
* **Persistencia:** Jakarta Persistence API (`jakarta.persistence`) e Hibernate ORM
* **Utilidades:** Project Lombok (`@Getter`, `@Setter`, `@AllArgsConstructor`, `@ToString`)

## Ejecución

1. Asegúrate de tener configurada la unidad de persistencia `excursion-unit` en `src/main/resources/META-INF/persistence.xml`.
2. Verifica que el proceso tenga permisos de escritura para crear la ruta `/bd` en la raíz del sistema de archivos (o ajusta la ruta en `Main.java` según tu entorno).
3. Compila y ejecuta la clase `org.example.Main`.

---
