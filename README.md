# GymFit Center A.D. — BaseApp

En este repositorio he ido montando la base de la aplicación **GymFit Center A.D.** en Android con Kotlin, centrándome en las versiones **1.1 y 1.2** y subiendo los cambios por partes con commits separados.

## Cómo he ido trabajando

Empecé por los datos y la lógica antes de pasar a las pantallas:

1. **Modelos (`modelos/`):** creé `ZonaGimnasio` y `ClaseGimnasio` para representar las zonas del gimnasio y las clases que se imparten.
2. **Acceso a datos y repositorio (`dao/`, `repositorios/`):** hice `ClaseDao` para gestionar la lista de clases (consultar, buscar, insertar, actualizar y borrar) y `RepositorioGimnasio` para guardar las zonas y tener unas clases de ejemplo cargadas en memoria.
3. **Controlador y actividad principal (`controladores/`, `ActividadPrincipal`):** creé `ClaseControlador` para que las vistas trabajen con los datos a través de él, y preparé `ActividadPrincipal` con un diseño dividido en dos zonas (`FragmentContainerView`), dejando la de arriba como máximo a un 20 % de alto y el resto abajo.
4. **Listado horizontal de zonas (`adaptadores/`, `fragmentos/`):** monté `ZonaAdaptador` y `ZonaFragmento` con un `RecyclerView` en horizontal para deslizar las zonas del gimnasio y mostrar un aviso al pulsar una.
5. **Diálogos y CRUD vertical de clases (`dialogos/`, `ClaseAdaptador`, `ClaseFragmento`):** creé los diálogos con `DialogFragment` para añadir una clase, editarla o confirmar antes de borrar, y los conecté con `ClaseFragmento` y `ClaseAdaptador` sobre un `RecyclerView` vertical para que la lista se actualice al momento.
6. **Ajustes de vista y manifest (`ViewBinding`, `AndroidManifest.xml`):** activé `ViewBinding` para manejar los layouts de forma segura y dejé configurada `ActividadPrincipal` en el manifest.

Ir haciéndolo paso a paso y en commits pequeños me ha permitido ir probando cada pieza sin liarme y tener claro qué hace cada carpeta del proyecto.
