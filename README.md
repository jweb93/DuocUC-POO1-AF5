![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Actividad Formativa 4 – Desarrollo Orientado a Objetos I

## 💻 Proyecto: Llanquihue Tour App
## 👤 Autor del proyecto
- **Nombre completo:** Javier Rojas
- **Sección:** PRY2202-001A
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## 📘 Descripción general del sistema
Este proyecto da respuesta a la Actividad Formativa 4 de la asignatura 
*Desarrollo Orientado a Objetos I*, en la cual se busca 
desarrollar un programa Java que aplique jerarquías de clases
con herencia simple. 

El programa desarrollado trabaja con las siguientes clases:
1. **ServicioTuristico**: representa un servicio turístico genérico que posee
nombre y duración en horas.
2. **RutaGastronómica**: representa un tipo de servicio turístico, de modo que hereda
de la clase ServicioTurístico y además incorpora número de paradas.
3. **PaseoLacustre**: representa un tipo de servicio turístico, de modo que hereda
   de la clase ServicioTurístico y además incorpora tipo de embarcación.
5. **ExcursionCultural**: representa un tipo de servicio turístico, de modo que hereda
   de la clase ServicioTurístico y además incorpora lugar histórico.
6. **GestorServicios**: clase destinada a declarar e instanciar objetos de las
clases anteriores con la finalidad de imprimirlas en consola.
7. **Main**: clase principal que ejecuta el programa. Inicializa un objeto
de la clase GestorServicios para imprimir el listado Servicios turísticos creados.

---

## 🧱 Estructura general del proyecto

```plaintext
src
├── data
│   └── GestorServicios.java
├── model
│   ├── ExcursionCultural.java
│   ├── PaseoLacustre.java
│   ├── RutaGastronomica.java
│   └── ServicioTuristico.java
└── ui
    └── Main.java
````

---



## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clone el repositorio desde GitHub:

```bash
git clone https://github.com/jweb93/DuocUC-POO1-AF4.git
```

2. Abra el proyecto en IntelliJ IDEA.

3. Ejecute el archivo `Main.java` desde el paquete `ui`.

---

**Repositorio GitHub:** https://github.com/jweb93/DuocUC-POO1-AF4
**Fecha de entrega:** \[23/06/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones 




