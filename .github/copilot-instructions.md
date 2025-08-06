<!-- Use this file to provide workspace-specific custom instructions to Copilot. For more details, visit https://code.visualstudio.com/docs/copilot/copilot-customization#_use-a-githubcopilotinstructionsmd-file -->

Este proyecto utiliza Java 21, Gradle y Spring Boot con arquitectura limpia. Sigue la estructura de carpetas y convenciones del workspace para generar código.
solo pueden haber anotaciones en la capa de infraestructura.
los controller se comunican con la capa de aplicacion. en esta capa, estan las interfaces de casos de uso en los puertos de entrada y tambien en los puertos de salida estan las interfaces de repositorios.
en una carpeta de servicios en aplicacion, estan las clases que implementan los casos de uso y se comunican con los repositorios.
hay una clase de   configuracion que se encarga de la configuracion de los beans y la inyeccion de dependencias.
los repositorios estan en la capa de infraestructura y se comunican con la base de datos.
crea un test de arquitectura, que valide que las capas esten bien definidas y que no haya dependencias circulares entre ellas, que no se utilicen anotaciones ni frameworks en las capas de dominio y aplicacion, y que los repositorios esten bien definidos en la capa de infraestructura. 
