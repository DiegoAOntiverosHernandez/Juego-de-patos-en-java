# 🦆 Cacería de Patos - Java Swing Game

¡Bienvenido a **Cacería de Patos**! Este es un videojuego clásico de estilo arcade desarrollado en **Java** usando las bibliotecas gráficas **Swing** y **AWT**. Pon a prueba tus reflejos y puntería a través de tres desafiantes niveles con mecánicas de juego progresivas.

---

## 🎮 Descripción del Juego

El juego está inspirado en los clásicos arcade de disparo al blanco. El jugador debe mover su mira (cursor personalizado) para apuntar y disparar a los patos que cruzan la pantalla de lado a lado. Cada pato tiene diferentes velocidades, comportamientos y puntuaciones.

### 🕹️ Niveles de Juego

*   **Menú Principal:** Pantalla de inicio con música de fondo retro en bucle, fuente tipográfica personalizada y un botón de inicio interactivo con textura de madera.
*   **Nivel 1 (Puntuación):** El objetivo es conseguir **350 puntos** en un tiempo límite de **300 segundos**. Cuenta con 6 patos moviéndose a velocidades estándar. Un pato rápido especial otorga 100 puntos extra.
*   **Nivel 2 (Cantidad):** El objetivo cambia. Debes derribar un total de **35 patos** en **300 segundos**. Se invierten las trayectorias de vuelo, se aceleran los movimientos y aparece un pato dorado ultra-rápido que otorga 4 bajas de golpe si logras darle.
*   **Nivel 3 (Precisión - Nivel Final):** ¡Solo tienes **5 balas** y un único pato! Debes cazar al pato final (que se mueve a máxima velocidad) antes de quedarte sin munición o agotar el temporizador.

---

## 🚀 Características Técnicas

*   **Interfaz Gráfica Retro:** Uso de cursores personalizados en forma de mira (`crosshair`), fondos en formato GIF animado para simular escenarios vivos, y fuentes TTF personalizadas.
*   **Efectos de Sonido Dinámicos:** Sonidos individuales de disparos, graznidos al acertar o cuando pasas el cursor sobre un pato vivo, y música de fondo única para cada nivel.
*   **Animación Física:** Movimiento e inversión de sprites de los patos gestionado mediante `javax.swing.Timer`.
*   **Gestión Asíncrona:** Uso de `SwingWorker` para manejar la desactivación temporal, daño gráfico y reactivación de los patos abatidos sin congelar el hilo principal de la interfaz.

---

## 🛠️ Tecnologías Utilizadas

*   **Lenguaje:** Java SE 17+
*   **Librería Gráfica:** Java Swing & AWT (JFrame, JPanel, JButton, Graphics, etc.)
*   **Audio:** Java Sound API (`Clip`, `AudioSystem`)
*   **Entorno de desarrollo sugerido:** Eclipse IDE / IntelliJ IDEA

---

## 📦 Cómo Ejecutar el Proyecto

1. Clona este repositorio en tu máquina local:
   ```bash
   git clone https://github.com/tu-usuario/caceria-de-patos.git
