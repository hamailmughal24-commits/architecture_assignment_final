package view;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

/**
 * Shared colours, fonts and component styling for the depot desk window.
 */
final class UiStyle {

    static final Color NAVY = new Color(0x16324F);
    static final Color NAVY_DEEP = new Color(0x0E2438);
    static final Color TEAL = new Color(0x0F766E);
    static final Color TEAL_DARK = new Color(0x0B5E58);
    static final Color BG = new Color(0xEEF2F6);
    static final Color CARD = Color.WHITE;
    static final Color LINE = new Color(0xD5DEE8);
    static final Color TEXT = new Color(0x1C2833);
    static final Color MUTED = new Color(0x5C6B7A);
    static final Color ROW_ALT = new Color(0xF7F9FB);
    static final Color SELECT = new Color(0xE5F4F2);
    static final Color SUCCESS = new Color(0x047857);
    static final Color WARNING = new Color(0xB45309);
    static final Color DANGER = new Color(0xB91C1C);
    static final Color BADGE = new Color(0xE8EEF5);

    static final Font TITLE = new Font("Segoe UI", Font.BOLD, 22);
    static final Font SUBTITLE = new Font("Segoe UI", Font.PLAIN, 13);
    static final Font SECTION = new Font("Segoe UI", Font.BOLD, 15);
    static final Font BODY = new Font("Segoe UI", Font.PLAIN, 14);
    static final Font SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    static final Font BADGE_FONT = new Font("Segoe UI", Font.BOLD, 12);

    private UiStyle() {
    }

    static void installLookAndFeel() {
        try {
            UIManager.put("control", BG);
            UIManager.put("nimbusBase", new Color(0x1B4F72));
            UIManager.put("nimbusBlueGrey", new Color(0xD6DEE6));
            UIManager.put("text", TEXT);
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
            // Keep the platform look and feel if Nimbus is unavailable.
        }
    }

    static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
                new javax.swing.border.LineBorder(LINE, 1, true),
                BorderFactory.createEmptyBorder(14, 16, 14, 16));
    }

    static JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(SECTION);
        label.setForeground(NAVY);
        return label;
    }

    static JLabel countBadge(String text) {
        JLabel badge = new JLabel(text);
        badge.setFont(BADGE_FONT);
        badge.setForeground(NAVY);
        badge.setOpaque(true);
        badge.setBackground(BADGE);
        badge.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        return badge;
    }

    static void styleList(JList<?> list) {
        list.setFont(BODY);
        list.setBackground(CARD);
        list.setForeground(TEXT);
        list.setSelectionBackground(SELECT);
        list.setSelectionForeground(TEXT);
        list.setFixedCellHeight(46);
        list.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
    }

    static JScrollPane scroll(JComponent view) {
        JScrollPane scroll = new JScrollPane(view);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(CARD);
        scroll.setBackground(CARD);
        return scroll;
    }

    static void stylePrimaryButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(TEAL);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
    }

    static void styleSecondaryButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(NAVY);
        button.setBackground(CARD);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
                new javax.swing.border.LineBorder(new Color(0xB7C4D2), 1, true),
                BorderFactory.createEmptyBorder(9, 18, 9, 18)));
    }

    static String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
