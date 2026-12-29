/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import model.Parcel;
import model.ParcelMap;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/** Displays the list of parcels still awaiting collection. */
public class ParcelListPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> parcelList = new JList<>(listModel);
    private final JLabel countBadge = UiStyle.countBadge("0");
    private final JLabel emptyLabel = new JLabel("No parcels are waiting for collection.", SwingConstants.CENTER);
    private final JScrollPane scrollPane = UiStyle.scroll(parcelList);

    /**
     * Creates the panel that lists the parcels awaiting collection.
     */
    public ParcelListPanel() {
        setLayout(new BorderLayout(0, 10));
        setBackground(UiStyle.CARD);
        setBorder(UiStyle.cardBorder());

        emptyLabel.setFont(UiStyle.BODY);
        emptyLabel.setForeground(UiStyle.MUTED);

        UiStyle.styleList(parcelList);
        parcelList.setCellRenderer(new StripeRenderer());

        JPanel heading = new JPanel(new BorderLayout(8, 0));
        heading.setOpaque(false);
        heading.add(UiStyle.sectionTitle("Parcels awaiting collection"), BorderLayout.WEST);
        heading.add(countBadge, BorderLayout.EAST);

        JLabel hint = new JLabel("Longest wait shown first");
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
     * Redisplays the uncollected parcels in the given ParcelMap, longest
     * waiting first (see ParcelMap.getUncollectedSortedByDaysInDepot).
     *
     * @param parcelMap the parcels to display
     */
    public void refresh(ParcelMap parcelMap) {
        listModel.clear();
        if (parcelMap == null) {
            countBadge.setText("0");
            scrollPane.setViewportView(emptyLabel);
            return;
        }
        List<Parcel> parcels = parcelMap.getUncollectedSortedByDaysInDepot();
        countBadge.setText(String.valueOf(parcels.size()));
        for (int i = 0; i < parcels.size(); i++) {
            Parcel parcel = parcels.get(i);
            int days = parcel.getDaysInDepot();
            String daysColor = days >= 8 ? "#B91C1C" : (days >= 4 ? "#B45309" : "#047857");
            String dayWord = days == 1 ? "day" : "days";
            listModel.addElement("<html><span style='font-family:Segoe UI; font-size:13px;'>"
                    + "<b style='color:#16324F;'>" + UiStyle.escape(parcel.getId()) + "</b>"
                    + "&nbsp;&nbsp;<span style='color:#5C6B7A;'>" + parcel.getWeight() + " kg</span>"
                    + "&nbsp;&nbsp;<span style='color:" + daysColor + ";'>" + days + " " + dayWord + " waiting</span>"
                    + "</span></html>");
        }
        scrollPane.setViewportView(parcels.isEmpty() ? emptyLabel : parcelList);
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
