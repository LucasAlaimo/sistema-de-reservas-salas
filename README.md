# Sistema de reservas de salas de ensayo

Proyecto de práctica y portfolio desarrollado para un local de ensayo ficticio. La aplicación ya permite crear una cuenta, iniciar sesión y consultar cuatro salas. El objetivo de la próxima etapa es que una banda pueda elegir fecha y horario, solicitar una sala disponible y consultar la respuesta del administrador.

[Ver la aplicación en alwaysdata](https://still.alwaysdata.net/reservas/)

## Recorrido disponible

1. Crear una cuenta de cliente con nombre, correo y contraseña.
2. Iniciar sesión para entrar a la portada privada.
3. Consultar el listado de salas almacenadas en PostgreSQL.
4. Cerrar sesión. Las páginas privadas requieren autenticación.

## Tecnologías

Java 21, Spring Boot, Spring MVC, Spring Security, Thymeleaf y PostgreSQL. La aplicación consulta los datos con JdbcTemplate. Los estilos se escriben en SCSS y se compilan a CSS con Sass y npm. Maven genera el JAR que se despliega en alwaysdata.

## Próximos pasos

- Presentar el estudio y sus servicios ficticios en la pantalla de acceso.
- Mostrar en el inicio las salas disponibles para la fecha y franja elegidas.
- Incorporar un menú con el usuario conectado y la edición de su perfil.
- Permitir solicitar reservas, ver las próximas, consultar el historial y cancelar.
- Incorporar la confirmación manual por parte del administrador. Una reserva pendiente o confirmada bloqueará la sala durante esa franja. Un rechazo o una cancelación la liberará.
- Crear el panel de administración para gestionar reservas, agregar salas e importar reservas desde CSV con su estado por fila.
