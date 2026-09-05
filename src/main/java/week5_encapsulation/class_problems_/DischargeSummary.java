package week5_encapsulation.class_problems;

import java.util.Arrays;

public class DischargeSummary {
    private final String patientId;
    private final String[] medicationCodes;

    static {
        System.out.println("DischargeSummary System Initialized.");
    }

    public DischargeSummary(String patientId, String[] medicationCodes) {
        this.patientId = patientId;
        if (medicationCodes == null) {
            throw new IllegalArgumentException("Medication codes cannot be null");
        }
        for (String code : medicationCodes) {
            if (code == null || !code.matches("MED-[A-Z]")) {
                throw new IllegalArgumentException("Invalid medication code format: " + code);
            }
        }
        this.medicationCodes = Arrays.copyOf(medicationCodes, medicationCodes.length);
    }

    public final String getPatientId() {
        return patientId;
    }

    public final String[] getMedicationCodes() {
        return Arrays.copyOf(medicationCodes, medicationCodes.length);
    }

    public DischargeSummary withCorrectedMedication(int index, String newCode) {
        String[] updatedCodes = getMedicationCodes();
        updatedCodes[index] = newCode;
        return new DischargeSummary(this.patientId, updatedCodes);
    }

    public static String processNightlyBatch(DischargeSummary[] summaries) {
        int processed = 0;
        int nullSkipped = 0;
        int criticalCare = 0;
        int routine = 0;

        if (summaries != null) {
            for (DischargeSummary summary : summaries) {
                if (summary == null) {
                    nullSkipped++;
                } else {
                    processed++;
                    if (summary instanceof CriticalCareDischargeSummary) {
                        criticalCare++;
                    } else {
                        routine++;
                    }
                }
            }
        }
        return processed + " processed | " + nullSkipped + " null skipped | " + criticalCare + " critical-care | " + routine + " routine";
    }
}

class CriticalCareDischargeSummary extends DischargeSummary {
    private final int icuDays;

    public CriticalCareDischargeSummary(String patientId, String[] medicationCodes, int icuDays) {
        super(patientId, medicationCodes);
        this.icuDays = icuDays;
    }

    public int getIcuDays() {
        return icuDays;
    }
}