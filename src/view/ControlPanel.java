/*
 *  complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;
import model.ProcessingResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Holds the buttons the user interacts with to drive the simulation. */
public class ControlPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final JButton processNextButton = new JButton("Process Next Customer");
    private final JButton endDayButton = new JButton("End Day");

    /**
     * Creates the panel of buttons that drive the simulation. It must
     * contain at least a "Process Next Customer" button, which asks the
     * controller to process the next customer and shows the result in the
     * processing panel, and an "End Day" button, which asks the controller to
     * write the end-of-day report and log file and tells the user (with a
     * dialog) whether this succeeded. Use anonymous ActionListener classes,
     * not lambdas.
     *
     * @param controller      the controller that performs the actions
     * @param processingPanel the panel in which to show each processing result
     */
    public ControlPanel(final DepotController controller, final ProcessingPanel processingPanel) {
        setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 0));

        UiStyle.stylePrimaryButton(processNextButton);
        UiStyle.styleSecondaryButton(endDayButton);

        processNextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ProcessingResult result = controller.processNextCustomer();
                processingPanel.showResult(result);
            }
        });

        endDayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.endDay("end_of_day_report.txt", "depot_log.txt");
                    JOptionPane.showMessageDialog(
                            ControlPanel.this,
                            "The working day is closed.\n\nReport written to end_of_day_report.txt\nLog written to depot_log.txt",
                            "End of day",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            ControlPanel.this,
                            "The day could not be closed.\n\n" + ex.getMessage(),
                            "End Day Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        add(endDayButton);
        add(processNextButton);
    }
}
