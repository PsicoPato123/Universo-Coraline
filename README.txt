# UNIVERSO CORALINE 🌙🐈

## 1. Descripción del proyecto

Universo Coraline es una aplicación web inspirada en el libro Coraline, que permite explorar información sobre sus mundos, personajes, historias y objetos.

El proyecto fue desarrollado utilizando Java, Maven, Jakarta REST y tecnologías web como HTML y CSS, aplicando los principios de la programación orientada a objetos.

## 2. Arquitectura del proyecto

El sistema utiliza una arquitectura basada en MVC (Modelo-Vista-Controlador), organizada en los siguientes componentes:

- **Model:** contiene las clases que representan los elementos del universo, como Mundo, Personaje, Objeto, Historia, Lugar, Aventura, Capitulo y Evento.
- **View:** contiene las páginas HTML y los estilos CSS que permiten visualizar la información.
- **Controller:** gestiona las operaciones y comunica los servicios con las funcionalidades del sistema.
- **Service:** contiene la lógica de las operaciones.
- **Repository:** administra las colecciones de objetos en memoria.
- **Resources:** contiene los servicios REST que permiten consultar información mediante respuestas JSON.

## 3. Programación orientada a objetos

El proyecto aplica los siguientes conceptos:

- **Herencia:** las clases Humano, Animal y Otro heredan de la clase Personaje.
- **Abstracción:** Personaje es una clase abstracta que define características comunes.
- **Encapsulamiento:** los atributos de las clases se mantienen privados y se accede a ellos mediante métodos getters y setters.
- **Polimorfismo:** se utiliza mediante la herencia y las implementaciones de interfaces.

## 4. Interfaces y patrones de diseño

El proyecto implementa tres patrones de diseño:

### Crear
La clase CrearPersonaje permite crear personajes de diferentes tipos (Humano, Animal y Otro) sin tener que realizar directamente la construcción de cada subclase desde el código que solicita el objeto.

### Estrategia
La interfaz EstrategiaAventura permite definir diferentes formas de superar los desafíos de una aventura. Se implementa mediante las estrategias Sigilo, Ingenio y Valentía.

### Estado
La interfaz EstadoObjeto permite representar diferentes estados de un objeto. Se implementa mediante los estados Disponible, Usado y Bloqueado, permitiendo cambiar su comportamiento según su estado actual.

## 5. Tecnologías utilizadas

- Java.
- Maven.
- Jakarta EE.
- Jakarta REST (JAX-RS).
- Jersey.
- HTML5.
- CSS3.
- Apache Tomcat.

## 6. Ejecución del proyecto

El proyecto se desarrolló como una aplicación web Maven y puede ejecutarse desde NetBeans utilizando un servidor Apache Tomcat compatible con Jakarta EE 10.

## 7. Enlaces del proyecto

- GitHub: [Agregar enlace del repositorio]
- Aplicación desplegada: [Agregar URL si se encuentra disponible]
