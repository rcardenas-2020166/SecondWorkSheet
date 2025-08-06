package edu.gt.rodrigocardenas.umg.utils;

import java.awt.*;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

/**
 * Constantes para el diseño de la interfaz de usuario
 * Contiene colores, fuentes, dimensiones y estilos modernos
 */
public class UIConstants {
    
    // === COLORES MODERNOS ===
    public static final Color PRIMARY_COLOR = new Color(30, 136, 229);      // Azul más intenso
    public static final Color PRIMARY_DARK = new Color(21, 101, 192);       // Azul oscuro
    public static final Color SECONDARY_COLOR = new Color(40, 180, 99);     // Verde más intenso
    public static final Color ACCENT_COLOR = new Color(142, 68, 173);       // Púrpura
    public static final Color WARNING_COLOR = new Color(211, 84, 0);        // Naranja más intenso
    public static final Color DANGER_COLOR = new Color(192, 57, 43);        // Rojo más intenso
    
    // === COLORES DE FONDO ===
    public static final Color BACKGROUND_MAIN = new Color(248, 249, 250);   // Gris muy claro
    public static final Color BACKGROUND_CARD = Color.WHITE;                // Blanco
    public static final Color BACKGROUND_SIDEBAR = new Color(52, 58, 64);   // Gris oscuro
    
    // === COLORES DE TEXTO ===
    public static final Color TEXT_PRIMARY = new Color(33, 37, 41);         // Negro suave
    public static final Color TEXT_SECONDARY = new Color(108, 117, 125);    // Gris
    public static final Color TEXT_LIGHT = Color.WHITE;                     // Blanco
    public static final Color TEXT_MUTED = new Color(134, 142, 150);        // Gris claro
    
    // === FUENTES MODERNAS ===
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 14);
    
    // === DIMENSIONES ===
    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 800;
    public static final int BUTTON_HEIGHT = 45;
    public static final int INPUT_HEIGHT = 40;
    public static final int CARD_PADDING = 20;
    public static final int BORDER_RADIUS = 8;
    
    // === ESPACIADO ===
    public static final int SPACING_SMALL = 8;
    public static final int SPACING_MEDIUM = 16;
    public static final int SPACING_LARGE = 24;
    public static final int SPACING_XL = 32;
    
    // === BORDERS MODERNOS ===
    public static final Border CARD_BORDER = BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(222, 226, 230), 1),
        BorderFactory.createEmptyBorder(CARD_PADDING, CARD_PADDING, CARD_PADDING, CARD_PADDING)
    );
    
    public static final Border INPUT_BORDER = BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(206, 212, 218), 1),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    );
    
    public static final Border FOCUS_BORDER = BorderFactory.createLineBorder(PRIMARY_COLOR, 2);
    
    // === SOMBRAS (simuladas con borders) ===
    public static final Border SHADOW_BORDER = BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(0, 0, 2, 2, new Color(0, 0, 0, 20)),
        BorderFactory.createLineBorder(new Color(222, 226, 230), 1)
    );
}