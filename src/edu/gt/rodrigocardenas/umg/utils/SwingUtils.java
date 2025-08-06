package edu.gt.rodrigocardenas.umg.utils;

import javax.swing.*;
import java.awt.*;

/**
 * Utilidades para crear componentes Swing con estilos modernos
 */
public class SwingUtils {
    
    /**
     * Crea un botón moderno con estilo
     */
    public static JButton createModernButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(UIConstants.FONT_BUTTON);
        button.setBackground(backgroundColor);
        button.setForeground(new Color(33, 37, 41)); // Texto gris oscuro para mejor legibilidad
        button.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        
        return button;
    }
    
    /**
     * Crea un botón primario
     */
    public static JButton createPrimaryButton(String text) {
        return createModernButton(text, UIConstants.PRIMARY_COLOR);
    }
    
    /**
     * Crea un botón secundario
     */
    public static JButton createSecondaryButton(String text) {
        return createModernButton(text, UIConstants.SECONDARY_COLOR);
    }
    
    /**
     * Crea un botón de advertencia
     */
    public static JButton createWarningButton(String text) {
        return createModernButton(text, UIConstants.WARNING_COLOR);
    }
    
    /**
     * Crea un campo de texto moderno
     */
    public static JTextField createModernTextField(String placeholder) {
        JTextField textField = new JTextField();
        textField.setFont(UIConstants.FONT_REGULAR);
        textField.setBorder(UIConstants.INPUT_BORDER);
        textField.setPreferredSize(new Dimension(200, UIConstants.INPUT_HEIGHT));
        
        return textField;
    }
    
    /**
     * Crea un panel con estilo de tarjeta
     */
    public static JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(UIConstants.BACKGROUND_CARD);
        panel.setBorder(UIConstants.CARD_BORDER);
        return panel;
    }
    
    /**
     * Crea una etiqueta con estilo de título
     */
    public static JLabel createTitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UIConstants.FONT_TITLE);
        label.setForeground(UIConstants.TEXT_PRIMARY);
        return label;
    }
    
    /**
     * Crea una etiqueta con estilo de subtítulo
     */
    public static JLabel createSubtitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UIConstants.FONT_SUBTITLE);
        label.setForeground(UIConstants.TEXT_SECONDARY);
        return label;
    }
    
    /**
     * Crea una etiqueta regular
     */
    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UIConstants.FONT_REGULAR);
        label.setForeground(UIConstants.TEXT_PRIMARY);
        return label;
    }
}