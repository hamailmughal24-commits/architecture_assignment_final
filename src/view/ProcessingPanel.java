/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import model.ProcessingResult;

import javax.swing.*;
import java.awt.*;

/** Displays details of the parcel most recently processed by the worker. */
public class ProcessingPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final JLabel statusLabel = new JLabel("Ready");
    private final JLabel customerValue = metricValue("—");
    private final JLabel parcelValue = metricValue("—");
    private final JLabel feeValue = metricValue("—");
    private final JTextArea detailsArea = new JTextArea(2, 24);

    /**
     * Creates the panel that shows the outcome of the most recent
     * processing of a customer.
     */
    public ProcessingPanel() {
        setLayout(new BorderLayout(0, 10));
        setBackground(UiStyle.CARD);
        setBorder(UiStyle.cardBorder());

        statusLabel.setFont(UiStyle.BADGE_FONT);
        statusLabel.setOpaque(true);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        applyStatus(UiStyle.NAVY, UiStyle.BADGE);

        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);
        heading.add(UiStyle.sectionTitle("Current processing"), BorderLayout.WEST);
        heading.add(statusLabel, BorderLayout.EAST);

        JPanel metrics = new JPanel(new GridLayout(1, 3, 12, 0));
        metrics.setOpaque(false);
        metrics.add(metric("Customer", customerValue));
        metrics.add(metric("Parcel", parcelValue));
        metrics.add(metric("Fee", feeValue));

        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setFont(UiStyle.BODY);
        detailsArea.setForeground(UiStyle.MUTED);
        detailsArea.setBackground(UiStyle.CARD);
        detailsArea.setBorder(BorderFactory.createEmptyBorder(2, 2, 0, 2));
        detailsArea.setText("Press Process Next Customer to serve the person at the front of the queue.");

        add(heading, BorderLayout.NORTH);
        add(metrics, BorderLayout.CENTER);
        add(detailsArea, BorderLayout.SOUTH);
    }

    /**
     * Shows the given result: for a successful result, the customer's name,
     * the parcel ID and the fee; for a failed result, the failure message.
     * A null result clears the display.
     *
     * @param result the result to show (may be null)
     */
    public void showResult(ProcessingResult result) {
        if (result == null) {
            statusLabel.setText("Ready");
            applyStatus(UiStyle.NAVY, UiStyle.BADGE);
            customerValue.setText("—");
            parcelValue.setText("—");
            feeValue.setText("—");
            detailsArea.setText("Press Process Next Customer to serve the person at the front of the queue.");
            return;
        }
        if (result.isSuccess()) {
            statusLabel.setText("Collected");
            applyStatus(UiStyle.SUCCESS, new Color(0xE7F6EF));
            customerValue.setText(result.getCustomer().getName());
            parcelValue.setText(result.getParcel().getId());
            feeValue.setText(String.format("£%.2f", result.getFee()));
            detailsArea.setText("Customer: " + result.getCustomer().getName() + "\n"
                    + "Parcel: " + result.getParcel().getId() + "\n"
                    + "Fee: " + String.format("£%.2f", result.getFee()) + "\n"
                    + result.getMessage());
        } else {
            statusLabel.setText("Not collected");
            applyStatus(UiStyle.DANGER, new Color(0xFDECEC));
            customerValue.setText("—");
            parcelValue.setText("—");
            feeValue.setText("£0.00");
            detailsArea.setText(result.getMessage());
        }
    }

    private void applyStatus(Color foreground, Color background) {
        statusLabel.setForeground(foreground);
        statusLabel.setBackground(background);
    }

    private static JLabel metricValue(String text) {
        JLabel value = new JLabel(text);
        value.setFont(new Font("Segoe UI", Font.BOLD, 16));
        value.setForeground(UiStyle.TEXT);
        return value;
    }

    private static JPanel metric(String caption, JLabel value) {
        JLabel captionLabel = new JLabel(caption.toUpperCase());
        captionLabel.setFont(UiStyle.SMALL);
        captionLabel.setForeground(UiStyle.MUTED);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(true);
        panel.setBackground(UiStyle.ROW_ALT);
        panel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        captionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        value.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(captionLabel);
        panel.add(Box.createVerticalStrut(4));
        panel.add(value);
        return panel;
    }
}
