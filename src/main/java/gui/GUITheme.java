/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/**
 *
 * @author Cindrake Josh
 */
public class GUITheme {
    
    public static final Color NAVY_PRIMARY   = new Color(27, 42, 74);     
    public static final Color NAVY_ACTIVE    = new Color(45, 70, 118);    
    public static final Color BG_CANVAS      = new Color(241, 245, 249);  
    public static final Color CARD_BG        = Color.WHITE;
    public static final Color BORDER_LIGHT   = new Color(203, 213, 225);  
    public static final Color TEXT_DARK      = new Color(30, 41, 59);     
    public static final Color ACCENT_BLUE    = new Color(37, 99, 235);    
    public static final Color ROW_ALT        = new Color(248, 250, 252);  
    public static final Color ROW_SELECT     = new Color(219, 234, 254);  

    public static final Font FONT_BRAND      = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_LABEL      = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FONT_BODY       = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BUTTON     = new Font("Segoe UI", Font.BOLD, 12);

    public static void styleCardPanel(JPanel panel) {
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
    }


    public static void styleComboBox(JComboBox<?> combo) {
        combo.setFont(FONT_BODY);
        combo.setBackground(Color.WHITE);
        combo.setForeground(TEXT_DARK);
    }

    public static void styleButton(JButton btn, Color bgColor) {
        btn.setFont(FONT_BUTTON);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleTable(JTable table, JScrollPane scrollPane) {
        table.setFont(FONT_BODY);
        table.setForeground(TEXT_DARK);
        table.setRowHeight(28);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(226, 232, 240));
        table.setSelectionBackground(ROW_SELECT);
        table.setSelectionForeground(TEXT_DARK);

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_LABEL);
        header.setBackground(NAVY_ACTIVE);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 32));
        header.setReorderingAllowed(false);

        // Zebra striping + subtle cell padding
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                    JTable tbl, Object val, boolean isSelected, boolean hasFocus, int row, int col) {
                java.awt.Component c = super.getTableCellRendererComponent(tbl, val, isSelected, hasFocus, row, col);
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : ROW_ALT);
                }
                return c;
            }
        });

        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
    }
}
