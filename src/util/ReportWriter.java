/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package util;

import model.Parcel;
import model.ParcelMap;
import model.Worker;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Writes the end-of-day report: collected parcels (and their fees, if
 * known), uncollected parcels, and summary counts/totals.
 *
 * Since the ParcelMap only tracks whether a parcel is collected (not the
 * fee it was collected for), the report recomputes each collected
 * parcel's fee afresh using {@link Worker#calculateFee}, via a
 * short-lived Worker instance, so the report and the live processing use
 * exactly the same, single formula.
 */
public final class ReportWriter {

    private ReportWriter() {
        // utility class: no instances
    }

    /**
     * Writes the end-of-day report to the given file, using UTF-8 encoding.
     * The report contains, in this order:
     *   - a heading line "=== END OF DAY REPORT ===";
     *   - a "COLLECTED PARCELS:" section listing each collected parcel's ID and
     *     fee (recalculated with Worker.calculateFee), or "(none)";
     *   - an "UNCOLLECTED PARCELS:" section listing each uncollected parcel's
     *     ID, weight, dimensions and days in depot, or "(none)";
     *   - a "SUMMARY:" section with the lines "Total parcels: [n]",
     *     "Collected: [n]", "Uncollected: [n]" and
     *     "Total fees collected: £[total]" (total rounded to 2 decimal places).
     *
     * @param filePath  path of the report file to write
     * @param parcelMap the parcels to report on
     * @throws IOException if the file cannot be written
     */
    public static void writeReport(String filePath, ParcelMap parcelMap) throws IOException {
        Worker feeWorker = new Worker("Report");
        List<Parcel> allParcels = parcelMap.getAllParcels();

        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new OutputStreamWriter(
                    new FileOutputStream(filePath), StandardCharsets.UTF_8));

            writer.println("=== END OF DAY REPORT ===");
            writer.println();
            writer.println("COLLECTED PARCELS:");

            int collectedCount = 0;
            double totalFees = 0.0;
            boolean anyCollected = false;
            for (Parcel parcel : allParcels) {
                if (parcel.isCollected()) {
                    anyCollected = true;
                    collectedCount++;
                    double fee = feeWorker.calculateFee(parcel);
                    totalFees += fee;
                    writer.println(parcel.getId() + " - fee £" + fee);
                }
            }
            if (!anyCollected) {
                writer.println("(none)");
            }

            writer.println();
            writer.println("UNCOLLECTED PARCELS:");
            List<Parcel> uncollected = parcelMap.getUncollectedParcels();
            if (uncollected.isEmpty()) {
                writer.println("(none)");
            } else {
                for (Parcel parcel : uncollected) {
                    writer.println(parcel.getId()
                            + " weight=" + parcel.getWeight()
                            + " length=" + parcel.getLength()
                            + " width=" + parcel.getWidth()
                            + " height=" + parcel.getHeight()
                            + " daysInDepot=" + parcel.getDaysInDepot());
                }
            }

            totalFees = Math.round(totalFees * 100.0) / 100.0;
            writer.println();
            writer.println("SUMMARY:");
            writer.println("Total parcels: " + allParcels.size());
            writer.println("Collected: " + collectedCount);
            writer.println("Uncollected: " + uncollected.size());
            writer.println("Total fees collected: £" + totalFees);
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }
}
