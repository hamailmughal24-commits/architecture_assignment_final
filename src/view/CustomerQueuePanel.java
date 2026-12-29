/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import model.Customer;
import model.CustomerQueue;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/** Displays the current queue of customers waiting to be served. */
public class CustomerQueuePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> queueList = new JList<>(listModel);
    private final JLabel countBadge = UiStyle.countBadge("0");
    private final JLabel emptyLabel = new JLabel("The customer queue is empty.", SwingConstants.CENTER);
    private final JScrollPane scrollPane = UiStyle.scroll(queueList);

    /**
     * Creates the panel that lists the customers waiting in the queue.
     */
    public CustomerQueuePanel() {
        setLayout(new BorderLayout(0, 10));
        setBackground(UiStyle.CARD);
        setBorder(UiStyle.cardBorder());

        emptyLabel.setFont(UiStyle.BODY);
        emptyLabel.setForeground(UiStyle.MUTED);

        UiStyle.styleList(queueList);
        queueList.setCellRenderer(new StripeRenderer());

        JPanel heading = new JPanel(new BorderLayout(8, 0));
        heading.setOpaque(false);
        heading.add(UiStyle.sectionTitle("Customer queue"), BorderLayout.WEST);
        heading.add(countBadge, BorderLayout.EAST);

        JLabel hint = new JLabel("Front of the queue is served next");
        hint.setFont(UiStyle.SMALL);
        hint.setForeground(UiStyle.MUTED);

        JPanel header = new JPanel(new BorderLayout(0, 2));
        header.setOpaque(false);
        header.add(heading, BorderLayout.NORTH);
        header.add(hint, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Redisplays the queue so that it matches the current contents of the
     * given CustomerQueue, in queue order.
     *
     * @param customerQueue the queue to display
     */
    public void refresh(CustomerQueue customerQueue) {
        listModel.clear();
        if (customerQueue == null) {
            countBadge.setText("0");
            scrollPane.setViewportView(emptyLabel);
            return;
        }
        List<Customer> customers = customerQueue.getQueueSnapshot();
        countBadge.setText(String.valueOf(customers.size()));
        for (int i = 0; i < customers.size(); i++) {
            Customer customer = customers.get(i);
            String place = i == 0 ? "Next" : "#" + customer.getSequenceNumber();
            String placeColor = i == 0 ? "#0F766E" : "#5C6B7A";
            listModel.addElement("<html><span style='font-family:Segoe UI; font-size:13px;'>"
                    + "<span style='color:" + placeColor + ";'><b>" + place + "</b></span>"
                    + "&nbsp;&nbsp;<b style='color:#1C2833;'>" + UiStyle.escape(customer.getName()) + "</b>"
                    + "&nbsp;&nbsp;<span style='color:#5C6B7A;'>parcel " + UiStyle.escape(customer.getParcelId()) + "</span>"
                    + "</span></html>");
        }
        scrollPane.setViewportView(customers.isEmpty() ? emptyLabel : queueList);
    }

    private static final class StripeRenderer extends DefaultListCellRenderer {
        private static final long serialVersionUID = 1L;

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                       boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            label.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
            if (!isSelected) {
                label.setBackground(index % 2 == 0 ? UiStyle.CARD : UiStyle.ROW_ALT);
            }
            return label;
        }
    }
}
