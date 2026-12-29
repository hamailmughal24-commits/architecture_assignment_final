/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;

import javax.swing.*;
import java.awt.*;

/**
 * The main application window. Implements DepotController.DepotListener
 * (the Observer role) so that it is notified, and refreshes its child
 * panels, every time the model changes.
 */
public class DepotManagerFrame extends JFrame implements DepotController.DepotListener {

    private static final long serialVersionUID = 1L;

    static {
        UiStyle.installLookAndFeel();
    }

    private DepotController controller;
    private final ParcelListPanel parcelListPanel = new ParcelListPanel();
    private final CustomerQueuePanel customerQueuePanel = new CustomerQueuePanel();
    private final ProcessingPanel processingPanel = new ProcessingPanel();

    /**
     * Creates the main window: registers itself with the controller as a
     * DepotListener, lays out the parcel list, customer queue, processing and
     * control panels, and displays the initial state of the model.
     *
     * @param controller the application's controller
     */
    public DepotManagerFrame(DepotController controller) {
        this.controller = controller;
        this.controller.addListener(this);

        setTitle("Depot Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(UiStyle.BG);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(16, 16));
        body.setOpaque(false);
        body.setBorder(BorderFactory.createEmptyBorder(16, 18, 18, 18));

        JPanel centre = new JPanel(new GridLayout(1, 2, 16, 16));
        centre.setOpaque(false);
        centre.add(parcelListPanel);
        centre.add(customerQueuePanel);

        JPanel south = new JPanel(new BorderLayout(16, 16));
        south.setOpaque(false);
        south.add(processingPanel, BorderLayout.CENTER);
        south.add(new ControlPanel(controller, processingPanel), BorderLayout.SOUTH);

        body.add(centre, BorderLayout.CENTER);
        body.add(south, BorderLayout.SOUTH);
        add(body, BorderLayout.CENTER);

        onDepotUpdated();

        setSize(1080, 720);
        setMinimumSize(new Dimension(920, 620));
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UiStyle.NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(16, 22, 16, 22));

        JLabel title = new JLabel("Depot Manager");
        title.setFont(UiStyle.TITLE);
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Collection desk  ·  serve the queue and release parcels");
        subtitle.setFont(UiStyle.SUBTITLE);
        subtitle.setForeground(new Color(0xC5D4E4));

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.add(title);
        titles.add(Box.createVerticalStrut(4));
        titles.add(subtitle);

        JLabel mark = new JLabel("DM");
        mark.setFont(new Font("Segoe UI", Font.BOLD, 16));
        mark.setForeground(UiStyle.NAVY_DEEP);
        mark.setOpaque(true);
        mark.setBackground(new Color(0xD6E4F0));
        mark.setHorizontalAlignment(SwingConstants.CENTER);
        mark.setPreferredSize(new Dimension(46, 46));
        mark.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel brand = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        brand.setOpaque(false);
        brand.add(mark);
        brand.add(titles);
        header.add(brand, BorderLayout.WEST);
        return header;
    }

    /**
     * Called by the controller whenever the model changes: refreshes the
     * parcel list, customer queue and current processing panels from the
     * controller's model.
     */
    @Override
    public void onDepotUpdated() {
        parcelListPanel.refresh(controller.getParcelMap());
        customerQueuePanel.refresh(controller.getCustomerQueue());
        processingPanel.showResult(controller.getLastProcessingResult());
    }
}
