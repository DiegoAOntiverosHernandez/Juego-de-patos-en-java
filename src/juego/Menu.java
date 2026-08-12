package juego;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;


public class Menu {

    // Variable estática para controlar la música de fondo del menú
    static Clip clipMusica;

    // Clase interna para el fondo del menú
    public static class PanelFondo extends JPanel {
        private BufferedImage imagenBackground;
        
        public PanelFondo() {
            setLayout(null); 
            try {
                imagenBackground = ImageIO.read(new File("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\Escenario1.png"));
            } catch (Exception e) {
                System.out.println("Error al cargar el fondo del menú: " + e.getMessage());
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g); 
            if (imagenBackground != null) {
                g.drawImage(imagenBackground, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    // Método para reproducir la canción de fondo en bucle infinito
    public static void reproducirMusicaMenu(String rutaArchivo) {
        try {
            File archivo = new File(rutaArchivo);
            clipMusica = AudioSystem.getClip();
            clipMusica.open(AudioSystem.getAudioInputStream(archivo));
            
            // ACTIVA EL BUCLE INFINITO: La canción vuelve a empezar de forma automática al terminar
            clipMusica.loop(Clip.LOOP_CONTINUOUSLY); 
            clipMusica.start(); 
        } catch (Exception e) {
            System.out.println("Error al reproducir la música del menú: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        
        // 1. INICIAR LA CANCIÓN DE FONDO INMEDIATAMENTE
        reproducirMusicaMenu("C:\\Users\\USER\\eclipse-workspace\\juego\\audio\\Cancion-menu.wav");
        
        // Cargar fuente personalizada
        Font customFont = null;
        try {
            File archivoFuente = new File("C:\\Users\\USER\\eclipse-workspace\\juego\\Fuente\\Fifties Movies.ttf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, archivoFuente);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
        } catch (Exception e) {
            System.out.println("No se pudo cargar la fuente en el menú, se usará Arial: " + e.getMessage());
            customFont = new Font("Arial", Font.BOLD, 14); 
        }
        
        final Font FUENTE_TITULO = customFont.deriveFont(50f); 
        final Font FUENTE_BOTON = customFont.deriveFont(20f);  

        // Configurar ventana
        JFrame ventanaMenu = new JFrame("Menú Principal - Cacería de Patos");
        ventanaMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaMenu.setSize(800, 600);
        ventanaMenu.setResizable(false);
        
        PanelFondo panelMenu = new PanelFondo();
        ventanaMenu.setContentPane(panelMenu);
        ventanaMenu.setLocationRelativeTo(null);

        // Cursor mira
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Image imagenCursor = toolkit.getImage("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\crosshair.png");
        Cursor cursorPersonalizado = toolkit.createCustomCursor(imagenCursor, new Point(0, 0), "MiCursor");
        ventanaMenu.setCursor(cursorPersonalizado);

        // Título
        JLabel textoTitulo = new JLabel("CAZERIA DE PATOS", SwingConstants.CENTER);
        textoTitulo.setBounds(100, 80, 600, 80);
        textoTitulo.setFont(FUENTE_TITULO);
        textoTitulo.setForeground(Color.WHITE);
        panelMenu.add(textoTitulo);

        // Botón JUGAR con imagen de madera
        JButton botonPlay = new JButton("JUGAR");
        botonPlay.setBounds(275, 320, 250, 80); 
        botonPlay.setFont(FUENTE_BOTON);
        botonPlay.setForeground(Color.WHITE); 
        
        botonPlay.setHorizontalTextPosition(SwingConstants.CENTER);
        botonPlay.setVerticalTextPosition(SwingConstants.CENTER);
        
        botonPlay.setContentAreaFilled(false);          
        botonPlay.setBorderPainted(false);
        botonPlay.setFocusPainted(false);

        try {
            ImageIcon iconoMadera = new ImageIcon("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\play(1).png");
            Image imagenEscalada = iconoMadera.getImage().getScaledInstance(250, 80, Image.SCALE_SMOOTH);
            ImageIcon iconoFinal = new ImageIcon(imagenEscalada);
            botonPlay.setIcon(iconoFinal);
            botonPlay.setPressedIcon(iconoFinal); 
        } catch (Exception e) {
            System.out.println("Error al cargar la imagen del botón de madera: " + e.getMessage());
        }

        // Acción del botón modificada para pausar la música
        botonPlay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // DETENER LA MÚSICA: Apaga el audio del menú para que no se mezcle con el Nivel 1
                if (clipMusica != null && clipMusica.isRunning()) {
                    clipMusica.stop();
                    clipMusica.close(); // Libera la memoria del archivo de audio
                }
                
                ventanaMenu.dispose(); 
                juego.main(null);      
            }
        });

        panelMenu.add(botonPlay);
        ventanaMenu.setVisible(true);
    }
}