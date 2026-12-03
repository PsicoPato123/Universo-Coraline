# UNIVERSO CORALINE 🌙🐈‍⬛

## 1. Descripción del proyecto

Universo Coraline es una aplicación web inspirada en el universo de *Coraline*. Permite explorar información sobre sus mundos, personajes, historias y objetos, además de participar en una aventura interactiva ambientada en el Otro Mundo.

El proyecto fue desarrollado utilizando Java, Maven, Jakarta REST y tecnologías web como HTML, CSS y JavaScript, aplicando los principios de la programación orientada a objetos y una arquitectura organizada por capas.

## 2. Funcionalidades principales

La aplicación cuenta con las siguientes funcionalidades:

- **Exploración de mundos:** permite consultar información sobre los diferentes mundos del universo.
- **Personajes:** presenta personajes, sus características, personalidades y habilidades.
- **Historias:** permite consultar relatos relacionados con el universo Coraline.
- **Objetos:** muestra objetos especiales, sus poderes y efectos.
- **Aventura interactiva:** permite tomar decisiones que modifican el desarrollo de la historia.
- **Sistema de capítulos:** organiza la aventura en cuatro capítulos.
- **Sistema de inventario:** registra los objetos encontrados durante el recorrido.
- **Sistema de valentía:** representa el estado de la protagonista y puede influir en el desenlace.
- **Almas perdidas:** permite encontrar y rescatar tres almas en diferentes escenarios.
- **Archivo de descubrimientos:** registra los personajes y lugares descubiertos durante la aventura.
- **Múltiples finales:** incluye diferentes desenlaces según las decisiones y los elementos encontrados.
- **Guardado de partida:** conserva el progreso mediante localStorage del navegador.

## 3. Arquitectura del proyecto

El sistema utiliza una arquitectura organizada en los siguientes componentes:

- **Model:** contiene las clases que representan los elementos del universo, como Mundo, Personaje, Objeto, Historia, Lugar, Aventura, Capitulo y Evento.
- **View:** contiene las páginas HTML y los estilos CSS que permiten visualizar e interactuar con la información.
- **Controller:** gestiona las operaciones y comunica los servicios con las funcionalidades del sistema.
- **Service:** contiene la lógica de las operaciones.
- **Repository:** administra las colecciones de objetos en memoria.
- **Resources:** contiene los servicios REST que permiten consultar y gestionar información mediante respuestas JSON.

## 4. Programación orientada a objetos

El proyecto aplica los siguientes conceptos:

- **Herencia:** las clases Humano, Animal y Otro heredan de la clase Personaje.
- **Abstracción:** Personaje es una clase abstracta que define características comunes.
- **Encapsulamiento:** los atributos de las clases se mantienen privados y se accede a ellos mediante métodos getters y setters.
- **Polimorfismo:** se utiliza mediante la herencia y las implementaciones de interfaces.

## 5. Interfaces y patrones de diseño

El proyecto implementa tres patrones de diseño:

### Crear (Factory)

La clase CrearPersonaje permite crear personajes de diferentes tipos (Humano, Animal y Otro) sin tener que realizar directamente la construcción de cada subclase desde el código que solicita el objeto.

### Estrategia (Strategy)

La interfaz EstrategiaAventura permite definir diferentes formas de superar los desafíos de una aventura. Se implementa mediante las estrategias Sigilo, Ingenio y Valentía.

### Estado (State)

La interfaz EstadoObjeto permite representar diferentes estados de un objeto. Se implementa mediante los estados Disponible, Usado y Bloqueado, permitiendo cambiar su comportamiento según su estado actual.

## 6. Tecnologías utilizadas

- Java.
- Maven.
- Jakarta EE 10.
- Jakarta REST (JAX-RS).
- Jersey.
- HTML5.
- CSS3.
- JavaScript.
- Apache Tomcat 10.1.

## 7. Servicios REST

La aplicación dispone de servicios REST para consultar la información de sus módulos:

- `/resources/aventuras`
- `/resources/mundos`
- `/resources/personajes`
- `/resources/historias`
- `/resources/objetos`

El módulo de aventuras también permite registrar y consultar decisiones mediante sus endpoints correspondientes.

Las respuestas de los servicios se manejan en formato JSON.

## 8. Ejecución del proyecto

Para ejecutar la aplicación se necesitan:

- JDK compatible con el proyecto.
- Apache NetBeans.
- Apache Maven.
- Apache Tomcat 10.1 o un servidor compatible con Jakarta EE 10.

### Pasos para ejecutar

1. Abrir Apache NetBeans.
2. Seleccionar **File → Open Project**.
3. Buscar y abrir la carpeta del proyecto UniversoCoraline.
4. Esperar a que Maven descargue y configure las dependencias.
5. Configurar Apache Tomcat como servidor de ejecución.
6. Ejecutar el proyecto desde NetBeans.
7. Abrir la aplicación en el navegador:

`http://localhost:8080/UniversoCoraline/`

## 9. Estructura general

El proyecto está organizado en dos partes principales:

- **Código Java:** contiene los paquetes de configuración, modelos, repositorios, servicios, controladores y recursos REST.
- **Páginas web:** contiene los documentos HTML, estilos CSS, archivos JavaScript y recursos visuales de la aplicación.

## 10. Enlaces del proyecto

- **GitHub:** https://github.com/PsicoPato123/Universo-Coraline/tree/main

