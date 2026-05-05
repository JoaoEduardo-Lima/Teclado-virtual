/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.keyboardmuseu;


import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.event.*;

public class simpleKeyboard extends JPanel {
    private JTextField targetTextField;
    private JPanel keyboardPanel;
    private boolean isUpperCase = false;
    private boolean shiftPressed = false;
    
    // Darker Pastel Mars Colors
    private final Color MARS_BACKGROUND = new Color(235, 210, 190);
    private final Color MARS_KEY_DEFAULT = new Color(210, 180, 155);
    private final Color MARS_KEY_PRESSED = new Color(180, 150, 125);
    private final Color MARS_SPECIAL_KEY = new Color(195, 165, 140);
    private final Color MARS_ENTER_KEY = new Color(140, 180, 140);
    private final Color MARS_DELETE_KEY = new Color(200, 155, 155);
    private final Color MARS_SHIFT_ACTIVE = new Color(205, 155, 105);
    private final Color MARS_BORDER = new Color(150, 120, 100);
    private final Color MARS_TEXT = new Color(50, 35, 25);
    
    public simpleKeyboard() {
        setLayout(new BorderLayout());
        setBackground(MARS_BACKGROUND);
        
        keyboardPanel = new JPanel(new GridBagLayout());
        keyboardPanel.setBackground(MARS_BACKGROUND);
        keyboardPanel.setBorder(new EmptyBorder(10, 15, 10, 15));
        
        createKeyboard();
        add(keyboardPanel, BorderLayout.CENTER);
    }
    
    public void attachToTextField(JTextField textField) {
        this.targetTextField = textField;
    }
    
    private void createKeyboard() {
        keyboardPanel.removeAll();
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.insets = new Insets(4, 4, 4, 4);
        
        // COLUNA 1 - Number row
        gbc.gridy = 0;
        
        gbc.gridx = 0; gbc.gridwidth = 1; keyboardPanel.add(createButton("`"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 1; keyboardPanel.add(createButton("1"), gbc);
        gbc.gridx = 2; gbc.gridwidth = 1; keyboardPanel.add(createButton("2"), gbc);
        gbc.gridx = 3; gbc.gridwidth = 1; keyboardPanel.add(createButton("3"), gbc);
        gbc.gridx = 4; gbc.gridwidth = 1; keyboardPanel.add(createButton("4"), gbc);
        gbc.gridx = 5; gbc.gridwidth = 1; keyboardPanel.add(createButton("5"), gbc);
        gbc.gridx = 6; gbc.gridwidth = 1; keyboardPanel.add(createButton("6"), gbc);
        gbc.gridx = 7; gbc.gridwidth = 1; keyboardPanel.add(createButton("7"), gbc);
        gbc.gridx = 8; gbc.gridwidth = 1; keyboardPanel.add(createButton("8"), gbc);
        gbc.gridx = 9; gbc.gridwidth = 1; keyboardPanel.add(createButton("9"), gbc);
        gbc.gridx = 10; gbc.gridwidth = 1; keyboardPanel.add(createButton("0"), gbc);
        gbc.gridx = 11; gbc.gridwidth = 1; keyboardPanel.add(createButton("-"), gbc);
        gbc.gridx = 12; gbc.gridwidth = 1; keyboardPanel.add(createButton("="), gbc);
        gbc.gridx = 13; gbc.gridwidth = 2; keyboardPanel.add(createButton("Backspace"), gbc);
        
        // COLUNA 2 - QWERTY row
        gbc.gridy = 1;
        gbc.gridx = 0; gbc.gridwidth = 2; keyboardPanel.add(createButton("Tab"), gbc);
        gbc.gridx = 2; gbc.gridwidth = 1; keyboardPanel.add(createButton("Q"), gbc);
        gbc.gridx = 3; gbc.gridwidth = 1; keyboardPanel.add(createButton("W"), gbc);
        gbc.gridx = 4; gbc.gridwidth = 1; keyboardPanel.add(createButton("E"), gbc);
        gbc.gridx = 5; gbc.gridwidth = 1; keyboardPanel.add(createButton("R"), gbc);
        gbc.gridx = 6; gbc.gridwidth = 1; keyboardPanel.add(createButton("T"), gbc);
        gbc.gridx = 7; gbc.gridwidth = 1; keyboardPanel.add(createButton("Y"), gbc);
        gbc.gridx = 8; gbc.gridwidth = 1; keyboardPanel.add(createButton("U"), gbc);
        gbc.gridx = 9; gbc.gridwidth = 1; keyboardPanel.add(createButton("I"), gbc);
        gbc.gridx = 10; gbc.gridwidth = 1; keyboardPanel.add(createButton("O"), gbc);
        gbc.gridx = 11; gbc.gridwidth = 1; keyboardPanel.add(createButton("P"), gbc);
        gbc.gridx = 12; gbc.gridwidth = 1; keyboardPanel.add(createButton("["), gbc);
        gbc.gridx = 13; gbc.gridwidth = 1; keyboardPanel.add(createButton("]"), gbc);
        gbc.gridx = 14; gbc.gridwidth = 1; keyboardPanel.add(createButton("\\"), gbc);
        
        // COLUNA 3 - ASDF row
        gbc.gridy = 2;
        gbc.gridx = 0; gbc.gridwidth = 2; keyboardPanel.add(createButton("Caps"), gbc);
        gbc.gridx = 2; gbc.gridwidth = 1; keyboardPanel.add(createButton("A"), gbc);
        gbc.gridx = 3; gbc.gridwidth = 1; keyboardPanel.add(createButton("S"), gbc);
        gbc.gridx = 4; gbc.gridwidth = 1; keyboardPanel.add(createButton("D"), gbc);
        gbc.gridx = 5; gbc.gridwidth = 1; keyboardPanel.add(createButton("F"), gbc);
        gbc.gridx = 6; gbc.gridwidth = 1; keyboardPanel.add(createButton("G"), gbc);
        gbc.gridx = 7; gbc.gridwidth = 1; keyboardPanel.add(createButton("H"), gbc);
        gbc.gridx = 8; gbc.gridwidth = 1; keyboardPanel.add(createButton("J"), gbc);
        gbc.gridx = 9; gbc.gridwidth = 1; keyboardPanel.add(createButton("K"), gbc);
        gbc.gridx = 10; gbc.gridwidth = 1; keyboardPanel.add(createButton("L"), gbc);
        gbc.gridx = 11; gbc.gridwidth = 1; keyboardPanel.add(createButton(";"), gbc);
        gbc.gridx = 12; gbc.gridwidth = 1; keyboardPanel.add(createButton("'"), gbc);
        gbc.gridx = 13; gbc.gridwidth = 2; keyboardPanel.add(createButton("Enter"), gbc);
        
        // COLUNA 4 - ZXCV row
        gbc.gridy = 3;
        gbc.gridx = 0; gbc.gridwidth = 2; keyboardPanel.add(createButton("Shift"), gbc);
        gbc.gridx = 2; gbc.gridwidth = 1; keyboardPanel.add(createButton("Z"), gbc);
        gbc.gridx = 3; gbc.gridwidth = 1; keyboardPanel.add(createButton("X"), gbc);
        gbc.gridx = 4; gbc.gridwidth = 1; keyboardPanel.add(createButton("C"), gbc);
        gbc.gridx = 5; gbc.gridwidth = 1; keyboardPanel.add(createButton("V"), gbc);
        gbc.gridx = 6; gbc.gridwidth = 1; keyboardPanel.add(createButton("B"), gbc);
        gbc.gridx = 7; gbc.gridwidth = 1; keyboardPanel.add(createButton("N"), gbc);
        gbc.gridx = 8; gbc.gridwidth = 1; keyboardPanel.add(createButton("M"), gbc);
        gbc.gridx = 9; gbc.gridwidth = 1; keyboardPanel.add(createButton(","), gbc);
        gbc.gridx = 10; gbc.gridwidth = 1; keyboardPanel.add(createButton("."), gbc);
        gbc.gridx = 11; gbc.gridwidth = 1; keyboardPanel.add(createButton("/"), gbc);
        gbc.gridx = 12; gbc.gridwidth = 3; keyboardPanel.add(createButton("Shift"), gbc);
        
        // ROW 5 - Space bar
        gbc.gridy = 4;
        gbc.gridx = 0; gbc.gridwidth = 15; keyboardPanel.add(createButton("Space"), gbc);
        
        keyboardPanel.revalidate();
        keyboardPanel.repaint();
    }
    
    private JButton createButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int arcSize = 12;
                if (getModel().isPressed()) {
                    g2.setColor(MARS_KEY_PRESSED);
                } else {
                    if (text.equals("Shift") || text.equals("Caps") || text.equals("Tab")) {
                        g2.setColor(shiftPressed ? MARS_SHIFT_ACTIVE : MARS_SPECIAL_KEY);
                    } else if (text.equals("Enter")) {
                        g2.setColor(MARS_ENTER_KEY);
                    } else if (text.equals("Backspace")) {
                        g2.setColor(MARS_DELETE_KEY);
                    } else if (text.equals("Space")) {
                        g2.setColor(MARS_SPECIAL_KEY);
                    } else {
                        g2.setColor(MARS_KEY_DEFAULT);
                    }
                }
                
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), arcSize, arcSize));
                g2.setColor(MARS_BORDER);
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, arcSize, arcSize));
                
                g2.dispose();
                super.paintComponent(g);
            }
        };
        
        // Make text smaller for special keys that are wider
        if (text.equals("Backspace") || text.equals("Enter") || text.equals("Shift") || text.equals("Caps") || text.equals("Tab")) {
            button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        } else {
            button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        }
        
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setForeground(MARS_TEXT);
        
        button.setPreferredSize(new Dimension(0, 55));
        
        // Touch feedback
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                button.repaint();
                button.setFont(new Font("Segoe UI", Font.BOLD, button.getFont().getSize() + 2));
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                int originalSize = (text.equals("Backspace") || text.equals("Enter") || text.equals("Shift") || text.equals("Caps") || text.equals("Tab")) ? 13 : 16;
                button.setFont(new Font("Segoe UI", Font.BOLD, originalSize));
                button.repaint();
            }
        });
        
        button.addActionListener(e -> handleKeyPress(text));
        
        return button;
    }
    
    private void handleKeyPress(String key) {
        if (targetTextField == null) return;
        
        String currentText = targetTextField.getText();
        
        switch (key) {
            case "Backspace":
                if (currentText.length() > 0) {
                    targetTextField.setText(currentText.substring(0, currentText.length() - 1));
                }
                break;
            case "Space":
                targetTextField.setText(currentText + " ");
                break;
            case "Enter":
                targetTextField.transferFocus();
                break;
            case "Shift":
                shiftPressed = !shiftPressed;
                if (shiftPressed) {
                    isUpperCase = true;
                } else {
                    isUpperCase = false;
                }
                createKeyboard();
                break;
            case "Caps":
                isUpperCase = !isUpperCase;
                createKeyboard();
                break;
            case "Tab":
                targetTextField.transferFocus();
                break;
            default:
                if (key.length() == 1) {
                    if (shiftPressed || isUpperCase) {
                        String shifted = getShiftedChar(key);
                        targetTextField.setText(currentText + shifted);
                    } else {
                        targetTextField.setText(currentText + key.toLowerCase());
                    }
                } else {
                    targetTextField.setText(currentText + key);
                }
                
                if (shiftPressed && !isUpperCase) {
                    shiftPressed = false;
                    createKeyboard();
                }
                break;
        }
        
        targetTextField.setCaretPosition(targetTextField.getText().length());
    }
    
    private String getShiftedChar(String key) {
        switch(key) {
            case "`": return "~";
            case "1": return "!";
            case "2": return "@";
            case "3": return "#";
            case "4": return "$";
            case "5": return "%";
            case "6": return "^";
            case "7": return "&";
            case "8": return "*";
            case "9": return "(";
            case "0": return ")";
            case "-": return "_";
            case "=": return "+";
            case "[": return "{";
            case "]": return "}";
            case "\\": return "|";
            case ";": return ":";
            case "'": return "\"";
            case ",": return "<";
            case ".": return ">";
            case "/": return "?";
            default: return key.toUpperCase();
        }
    }
    
    public void resetKeyboard() {
        shiftPressed = false;
        isUpperCase = false;
        createKeyboard();
    }
    
    public void setCapsLock(boolean enabled) {
        this.isUpperCase = enabled;
        if (!enabled) {
            this.shiftPressed = false;
        }
        createKeyboard();
    }
    
    public String getText() {
        if (targetTextField != null) {
            return targetTextField.getText();
        }
        return "";
    }
    
    public void setText(String text) {
        if (targetTextField != null) {
            targetTextField.setText(text);
        }
    }
}