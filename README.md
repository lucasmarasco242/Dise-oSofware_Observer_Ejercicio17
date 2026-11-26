Ejercicio 17 - Sistema de Suscripción a Canales de Video Streaming

Explicación del programa

En este ejercicio se implementó el patrón de diseño Observer con suscripciones filtradas por canal para notificar nuevos videos solo a los usuarios suscritos a ese canal, sin utilizar librerías externas ni imports.
El programa cuenta con:
- Una clase Video que almacena el identificador del canal y el título del video.
- Una interfaz ObservadorVideo con el método alSubirVideo(Video video).
- Una clase UsuarioSuscriptor que implementa ObservadorVideo y muestra la alerta al recibir un nuevo video.
- Una clase GestorCanales que indexa las suscripciones por canal y notifica únicamente a los seguidores del canal correspondiente.

Luego, dentro del método main, se suscriben usuarios a canales, se publican videos, se desuscribe a un usuario de un canal y se sube otro video.

Lógica utilizada

La lógica del programa consiste en:
- Encapsular los metadatos del video dentro de la clase Video.
- Definir una interfaz común ObservadorVideo para desacoplar GestorCanales de los suscriptores.
- Agrupar los observadores por identificador de canal para filtrar las notificaciones.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
[ALERTA -> Sofía] Nuevo video en CANAL_JAVA: Patrón Observer en Java desde cero
[ALERTA -> Tomás] Nuevo video en CANAL_JAVA: Patrón Observer en Java desde cero
[ALERTA -> Sofía] Nuevo video en CANAL_JUEGOS: Gameplay de plataformas
[ALERTA -> Tomás] Nuevo video en CANAL_JAVA: Colecciones y arreglos en Java

Captura de pantalla

<img width="827" height="219" alt="image" src="https://github.com/user-attachments/assets/0bbfb5c0-3ca2-44ad-9db6-f37a9c17bb60" />
