package juego;


import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Label;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.security.PrivateKey;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import javax.swing.UIManager;
import static javax.swing.JOptionPane.showMessageDialog;

public class juego3 {
	
     static int contador = 0;
     static int PATOS = 0;
     static int segundosRestantes = 300;
     static Timer timerMovimiento;       
     static Timer timerReloj;              // El temporizador del reloj   
     
     static Clip clipMusica;

     static int limiteClicks = 5; 
     static int contadorClicks = 0;
   //----
   //Fondo de pantalla:
   public static class PanelFondo extends JPanel {
   	private Image imagenBackground;
   	
   	public PanelFondo() {
           setLayout(null); // Mantenemos el diseño libre para tus botones
           try {
               // Cargamos con File porque es una ruta absoluta de tu PC
        	   imagenBackground = Toolkit.getDefaultToolkit().getImage("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\Escenario3.gif");
           } catch (Exception e) {
               System.out.println("Error al cargar el fondo: " + e.getMessage());
           }
       }

       @Override
       protected void paintComponent(Graphics g) {
           super.paintComponent(g); // Limpia el panel antes de pintar
           if (imagenBackground != null) {
               g.drawImage(imagenBackground, 0, 0, getWidth(), getHeight(), this);
           }
       }
   }
     
     public static void reproducirSonido(String rutaArchivo) {
    	    try {
    	    	File archivo = new File(rutaArchivo);
    	    	Clip clip = AudioSystem.getClip();
    	        clip.open(AudioSystem.getAudioInputStream(archivo));
    	        
    	        clip.start(); 
    	    } catch (Exception e) {
    	        System.out.println("Error al reproducir el sonido: " + e.getMessage());
    	    }
    	}
     public static void reproducirMusicaFondo(String rutaArchivo) {
         try {
             File archivo = new File(rutaArchivo);
             clipMusica = AudioSystem.getClip();
             clipMusica.open(AudioSystem.getAudioInputStream(archivo));
             clipMusica.loop(Clip.LOOP_CONTINUOUSLY); // Hace que la música se repita
             clipMusica.start(); 
         } catch (Exception e) {
             System.out.println("Error al reproducir la música de fondo: " + e.getMessage());
         }
     }
//Sonido de pato:
private static boolean Sonido_de_pato = false;


//----
    public static void main(String[] args) {
    	
    	//Musica de fondo:
    	reproducirMusicaFondo("C:\\Users\\USER\\eclipse-workspace\\juego\\audio\\Musica3.wav");

    	
    	//Fuente de letras:
    	Font customFont = null;
    	try {
            File archivoFuente = new File("C:\\Users\\USER\\eclipse-workspace\\juego\\Fuente\\Fifties Movies.ttf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, archivoFuente).deriveFont(24f);
            
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            
        } catch (Exception e) {
            System.out.println("No se pudo cargar la fuente, se usará la por defecto: " + e.getMessage());
            // Si falla el archivo, le asignamos una fuente del sistema para que no rompa el programa
            customFont = new Font("Arial", Font.BOLD, 14); 
        }
    	final Font FUENTE_FINAL = customFont;
//----
    	//TEXTOS:
    	JLabel TextoPATOS = new JLabel("Patos:" + PATOS);
    	TextoPATOS.setBounds(350, 25, 200, 30);
    	TextoPATOS.setFont(FUENTE_FINAL); 
    	TextoPATOS.setForeground(Color.WHITE);
    	
    	JLabel TextoContador = new JLabel("puntos: 0");
    	TextoContador.setBounds(10, 25, 200, 30);
    	TextoContador.setFont(FUENTE_FINAL);
    	TextoContador.setForeground(Color.WHITE);

    	JLabel TextoTiempo = new JLabel("Tiempo: " + segundosRestantes);
        TextoTiempo.setBounds(640, 20, 200, 30);
        TextoTiempo.setFont(new Font("Arial", Font.BOLD, 14));
    	TextoTiempo.setFont(FUENTE_FINAL);
    	TextoTiempo.setForeground(Color.yellow);
    	
    	JLabel Balas = new JLabel("Balas:"+limiteClicks);
    	Balas.setBounds(240, 20, 200, 30);
    	Balas.setFont(new Font("Arial", Font.BOLD, 14));
    	Balas.setFont(FUENTE_FINAL);
    	Balas.setForeground(Color.yellow);

    	
 //--  	
    	//Pantalla:
    	JFrame ventana = new JFrame();
    	ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	ventana.setLayout(null);
    	ventana.setSize(800, 600);
    	ventana.setResizable(false);
    	
    	PanelFondo panelJuego = new PanelFondo();
        ventana.setContentPane(panelJuego);
        ventana.setLocationRelativeTo(null);
        
//-----
      //Contador de clicks:
        panelJuego.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                if (limiteClicks > contadorClicks) {
                	limiteClicks--;
                    
                    Balas.setText(String.valueOf("Balas:" + limiteClicks));
                    System.out.println("Hiciste clic en el panel " + contadorClicks + " veces.");
                } else {
                    // Desactivamos el listener para que ya no registre más clics
                    ImageIcon iconoMensaje = new ImageIcon("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\Daño.png");
                    panelJuego.removeMouseListener(this);
                    JOptionPane.showMessageDialog(null, 
                    		"Se te acabaron las balas.",
                    		"Fin del juego :(",
                            JOptionPane.PLAIN_MESSAGE, 
                            iconoMensaje);
                    System.exit(0);
                    
                    
                }
                
            }
            
        });
//----    	
    	//Mensaje de nivel y objetivo:
    	JLabel mensajeCustom = new JLabel("<html><center>Nivel 3:<br>Consigue matar al unico pato antes de que se acabe el tiempo o se te acaben las balas</center></html>"); 
    	mensajeCustom.setFont(customFont);
        
        ImageIcon iconoMensaje = new ImageIcon("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\pato.png");
        reproducirSonido("C:\\Users\\USER\\eclipse-workspace\\juego\\audio\\Sonido-de-nivel.wav"); 

        JOptionPane.showMessageDialog(ventana, 
                mensajeCustom, 
                "¡PREPÁRATE!", // Título de la ventana
                JOptionPane.PLAIN_MESSAGE, 
                iconoMensaje); 
//----
      
    	//Cursor:
    	Toolkit toolkit = Toolkit.getDefaultToolkit();
    	Image imagenCursor = toolkit.getImage("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\crosshair2.png");
    	Cursor cursorPersonalizado = toolkit.createCustomCursor(imagenCursor, new Point(0, 0), "MiCursor");
    	ventana.setCursor(cursorPersonalizado);
    	
    	
    	
    	//Botonces patos:
        /*
    	JButton pato = new JButton("");
        pato.setBounds(80, 180, 80, 50);
        panelJuego.add(pato);

        JButton pato2  = new JButton("");
        pato2.setBounds(100, 400, 80, 50);
        panelJuego.add(pato2);
        
        JButton pato3  = new JButton("");
        pato3.setBounds(300, 300, 80, 50);
        panelJuego.add(pato3);
        
        JButton pato4  = new JButton("");
        pato4.setBounds(300, 450, 80, 50);
        panelJuego.add(pato4);
        
        JButton pato5  = new JButton("");
        pato5.setBounds(900, 250, 80, 50);
        panelJuego.add(pato5);
        
        JButton pato6  = new JButton("");
        pato6.setBounds(-200, 250, 80, 50);
        panelJuego.add(pato6);
        
        */
        
        // Pato añadido (Pato 7 súper rápido)
        JButton pato7  = new JButton("");
        pato7.setBounds(300, 250, 70, 55);
        panelJuego.add(pato7);
//----
        //LISTA DE BOTONES:
    	JButton[] misBotones = {pato7};
    	
    	//IMAGEN BASE DEL BOTON;
    	 ImageIcon IconoOriginalDerecho = new ImageIcon("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\pato.png");
    	 ImageIcon IconoOriginalIzquierdo = new ImageIcon("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\pato izquierdo.PNG");
    	 
    	//MOVIMIENTO DE Patos (Rutas y direcciones cambiadas para el nivel 2):
    	 /*
			final int[] velocidadboton1 = {4};       // Invierte dirección inicial (Derecha)
			final int[] velocidadboton2 = {-6};      // Invierte dirección inicial (Izquierda)
			final int[] velocidadboton3 = {7};       // Invierte dirección inicial (Derecha)
			final int[] velocidadboton4 = {-4};      // Invierte dirección inicial (Izquierda)
			final int[] velocidadboton5 = {5};       // Invierte dirección inicial (Derecha)
			final int[] velocidadboton6 = {-5};      // Invierte dirección inicial (Izquierda)
			*/
			final int[] velocidadboton7 = {16};      // Velocidad súper rápida para el nuevo pato

         for (JButton b : misBotones) {
             //Evita que el boton se ponga gris quita lineas y fondo:
             b.setContentAreaFilled(false);          
             b.setBorderPainted(false);
             b.setFocusPainted(false); 
             
             // Asignación de Sprites cambiados según la nueva dirección inicial del Nivel 2:
             if (b == pato7) {
                 b.setIcon(IconoOriginalDerecho); 
                 //Testeo:
             } else {
                 b.setIcon(IconoOriginalIzquierdo); 
             }
             
             //Accion encargada de hacer sonar a los patos si se pasa por encima el mouse antes de matarlos:
             b.addMouseListener(new MouseAdapter() {
                 @Override
                 public void mouseEntered(MouseEvent e) {
                	 if(!Sonido_de_pato) {
                     reproducirSonido("C:\\Users\\USER\\eclipse-workspace\\juego\\audio\\sonido-de-pato.wav"); // Ruta de audio
                     Sonido_de_pato= true;
                 }
                	 
              }
              
             });

         }
 //----        
         //IMAGEN BASE DEL pato PERO INVERTIDO:
         
         //CONTADOR DE PUNTOS:
        ActionListener accionClic = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
		//APAGAR BOTON:
	  	JButton Botonpresioanado = (JButton) e.getSource();
  		Botonpresioanado.setEnabled(false);
  		//Puntos por pato se coloca el valor de cada mas o menos puntos:
  		/*
  		if (Botonpresioanado == pato || Botonpresioanado == pato2 || Botonpresioanado == pato5 || Botonpresioanado == pato6) {  				
  				contador +=15;
  			}
			if(Botonpresioanado == pato3) {
				contador +=120;
		
			}
			if(Botonpresioanado == pato4) {
				
				contador += 8;
			}
			
			*/
			if(Botonpresioanado == pato7) { //   200 puntos al nuevo pato y darle a este pato son 4 pato mas
				contador += 200;
				PATOS += 4;
			}
//----  
			TextoContador.setText(String.valueOf("Puntos:" + contador));
			//contador de puntos: OBJETIVO
			if(contador >= 5550) {
				JLabel mensajevictoria = new JLabel("<html><center>Nivel 2:<br>Has completado el objetivo :D</center></html>"
						+ "puntaje"+contador);
				mensajevictoria.setFont(FUENTE_FINAL);
				
		        ImageIcon iconoMensaje = new ImageIcon("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\Trofe1(1).png");
		        
		        JOptionPane.showMessageDialog(ventana, 
		        		mensajevictoria, 
		                "¡FELICIDADES!", // Título de la ventana
		                JOptionPane.PLAIN_MESSAGE, 
		                iconoMensaje); 		
				System.exit(0);

			}
			
			//contador de patos: OBJETIVO DE ESTE NIVEL:
			PATOS += 1;
			TextoPATOS.setText(String.valueOf("Patos:" + PATOS));
			if(PATOS >= 1) {
				JLabel mensajevictoria = new JLabel("<html><center>Nivel 3:<br>Has completado el objetivo :D</center></html>"
						+ "puntaje"+contador);
				mensajevictoria.setFont(FUENTE_FINAL);
				
		        ImageIcon iconoMensaje = new ImageIcon("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\trofeo2.png");
		        reproducirSonido("C:\\Users\\USER\\eclipse-workspace\\juego\\audio\\you-win.wav");
        		reproducirSonido("C:/Users/USER/eclipse-workspace/juego/audio/Disparo.wav");


		        
		        JOptionPane.showMessageDialog(ventana, 
		        		mensajevictoria, 
		                "¡FELICIDADES!", // Título de la ventana
		                JOptionPane.PLAIN_MESSAGE, 
		                iconoMensaje); 		
				System.exit(0);
				 
		        // DETENER LA MÚSICA: Apaga el audio del menú para que no se mezcle con el Nivel 1
                if (clipMusica != null && clipMusica.isRunning()) {
                	clipMusica.stop();
                	clipMusica.close(); // Libera la memoria del archivo de audio
                }
			}
			
			
//----
    		reproducirSonido("C:/Users/USER/eclipse-workspace/juego/audio/Disparo.wav");
    		reproducirSonido("C:\\Users\\USER\\eclipse-workspace\\juego\\audio\\Sonido_de_cuak.wav");
    		

           //imagen de daño:
            ImageIcon icononuevo = new ImageIcon("C:\\Users\\USER\\eclipse-workspace\\juego\\imagenes\\Daño.png");
            Botonpresioanado.setIcon(icononuevo);
            Botonpresioanado.setDisabledIcon(icononuevo);
            Botonpresioanado.setIcon(icononuevo);
            
    		//REACTIVAR BOTON DESPUES DE UN TIEMPO:
    		SwingWorker<Void, Void> tiempo = new SwingWorker<Void, Void>(){
    			
    			 @Override
    	            protected Void doInBackground() throws Exception {
    				 
    				 //Desaparece al boton por medio segundo:
    				 Thread.sleep(500);
    				 Botonpresioanado.setVisible(false);
    	                //Pausar por 5 segundos (5000 milisegundos)
    	                Thread.sleep(5000);
    	                return null;
    	                
    	            }

    	            @Override
    	            protected void done() {
    	            	// Vuelve a aparecer en pantalla:
    	            	 Botonpresioanado.setVisible(true);   
    		            // Volver a activar el botón cuando termine el tiempo
     	            	Botonpresioanado.setEnabled(true);
     	            	Sonido_de_pato = false;
     	            	
    	            }
    	        };
    	        
    	        tiempo.execute();	
    		}

        };
			for (JButton b : misBotones) {
	            b.addActionListener(accionClic);
		}
		//Temporizador:
			timerReloj = new Timer(1000, new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                if (segundosRestantes > 0) {
	                    segundosRestantes--;
	                    TextoTiempo.setText("Tiempo: " + segundosRestantes);
	                } else {
	    		        reproducirSonido("C:\\Users\\USER\\eclipse-workspace\\juego\\audio\\game-over.wav"); 
	                    timerReloj.stop();
	                    timerMovimiento.stop(); // Congela a todos los patos
	                    JOptionPane.showMessageDialog(null, "¡Tiempo agotado! Fin del juego. Puntos totales: " + contador);

	                    ventana.dispose();
	    		        juego.main(null);
	    		        timerReloj.stop();
	    		        segundosRestantes = 300;
	    		        timerReloj.start();
	                }
	            }
	        });
			
			//MOVIEMIENTO DE PATOS (Nuevas rutas, puntos de origen y rebotes cruzados):
			timerMovimiento = new Timer(10, new ActionListener() {
	            	//Movimiento:
	                	// Posición inicial redistribuida para el Nivel 2:
	                    int x1 = -200; 
	                    int x2 = 900;
	                    int x3 = -400;
	                    int x4 = 850;
	                    int x5 = -100;
	                    int x6 = 1000;
	                    int x7 = -600; // Posición de inicio del nuevo pato ultra rápido
	                    
	    	            public void actionPerformed(ActionEvent e) {
	    	            	
	    	            	/*
	                        // Actualizar la coordenada X
	                        x1 += velocidadboton1[0];
	                        //Velocidad:
	                        if (x1 > ventana.getWidth() + 550) { // Considerar el ancho del botón
	                        	velocidadboton1[0] = -velocidadboton1[0];
	                        	pato.setIcon(IconoOriginalIzquierdo);
	                        }else if (x1 < -550) {
	                        	velocidadboton1[0] = -velocidadboton1[0];
	                        	pato.setIcon(IconoOriginalDerecho);
	        				}
	                        
	                        if(pato.isEnabled()) {
	                        pato.setLocation(x1, pato.getY());
	                        }
	                        
	                        x2 += velocidadboton2[0];
	                        if (x2 > ventana.getWidth() +1200 ) { // Considerar el ancho del botón
	                        	velocidadboton2[0] = -velocidadboton2[0];
	                        	pato2.setIcon(IconoOriginalIzquierdo);
	                        }else if (x2 < -1200) {
	                        	velocidadboton2[0] = -velocidadboton2[0];
	                        	pato2.setIcon(IconoOriginalDerecho);
	                        }
	                        if(pato2.isEnabled()) {
	                        	pato2.setLocation(x2, pato2.getY());
	                        }
	                        
	                        x3 += velocidadboton3[0];
	                        if (x3 > ventana.getWidth() +1500) { // Considerar el ancho del botón
	                        	velocidadboton3[0] = -velocidadboton3[0];
	                        	pato3.setIcon(IconoOriginalIzquierdo);
	                        }else if (x3 < -1500) { 
	                            velocidadboton3[0] = -velocidadboton3[0]; 
	                            pato3.setIcon(IconoOriginalDerecho);
	                        }
	                        if(pato3.isEnabled()) {
	                        	pato3.setLocation(x3, pato3.getY());
	                    	}
	                        x4 += velocidadboton4[0];
	                        if (x4 > ventana.getWidth() +250) { // Considerar el ancho del botón
	                        	velocidadboton4[0] = -velocidadboton4[0];
	                        	pato4.setIcon(IconoOriginalIzquierdo);
	                        }else if (x4 < -250) { 
	                            velocidadboton4[0] = -velocidadboton4[0]; 
	                            pato4.setIcon(IconoOriginalDerecho);
	                        }
	                        if(pato4.isEnabled()) {
	                        	pato4.setLocation(x4, pato4.getY());
	                    	}
	                        
	                        x5 += velocidadboton5[0];
	                        if (x5 < ventana.getWidth() /2) { // Considerar el ancho del botón
	                        	velocidadboton5[0] = -velocidadboton5[0];
	                        	pato5.setIcon(IconoOriginalDerecho);
	                        }else if (x5 > ventana.getWidth() +400) { 
	                            velocidadboton5[0] = -velocidadboton5[0]; 
	                            pato5.setIcon(IconoOriginalIzquierdo);
	                        }
	                        if(pato5.isEnabled()) {
	                        	pato5.setLocation(x5, pato5.getY());
	                    	}
	                        
	                        x6 += velocidadboton6[0];
	                        if (x6 > ventana.getWidth() /3) { // Considerar el ancho del botón
	                        	velocidadboton6[0] = -velocidadboton6[0];
	                        	pato6.setIcon(IconoOriginalIzquierdo);
	                        }else if (x6 < -700) { 
	                            velocidadboton6[0] = -velocidadboton6[0]; 
	                            pato6.setIcon(IconoOriginalDerecho);
	                        }
	                        if(pato6.isEnabled()) {
	                        	pato6.setLocation(x6, pato6.getY());
	                    	}
	                    	
	                    	*/
	                        
	                        // Animación física del nuevo Pato 7
	                        x7 += velocidadboton7[0];
	                        if (x7 > ventana.getWidth() + 600) {
	                        	velocidadboton7[0] = -velocidadboton7[0];
	                        	pato7.setIcon(IconoOriginalIzquierdo);
	                        } else if (x7 < -600) {
	                        	velocidadboton7[0] = -velocidadboton7[0];
	                        	pato7.setIcon(IconoOriginalDerecho);
	                        }
	                        if(pato7.isEnabled()) {
	                        	pato7.setLocation(x7, pato7.getY());
	                        }
	                    }
	    	            
	                });

	     
			
			timerMovimiento.start();
	        timerReloj.start();		                
	        panelJuego.addMouseListener(new MouseAdapter() {
		
        	public  void mouseClicked(MouseEvent e) {
        		reproducirSonido("C:/Users/USER/eclipse-workspace/juego/audio/Disparo.wav");
        		
        	
        	}
        });
//----			
        panelJuego.add(TextoContador);
        panelJuego.add(TextoPATOS);
        panelJuego.add(TextoTiempo);	
        panelJuego.add(Balas);
        
        ventana.setVisible(true);
        
	}
}