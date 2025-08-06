package edu.gt.rodrigocardenas.umg;

import edu.gt.rodrigocardenas.umg.gui.frames.NewFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Clase principal de la aplicación
 * Inicia la interfaz gráfica moderna de gestión de carros
 */
public class Main {
    public static void main(String[] args) {
        // Configurar Look and Feel para mejor apariencia
        try {
            // Usar el Look and Feel del sistema operativo
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("No se pudo establecer el Look and Feel del sistema: " + e.getMessage());
        }
        
        // Iniciar la aplicación en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                new NewFrame();
                System.out.println("🚗 Sistema de Gestión de Carros iniciado correctamente");
            } catch (Exception e) {
                System.err.println("Error al iniciar la aplicación: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}