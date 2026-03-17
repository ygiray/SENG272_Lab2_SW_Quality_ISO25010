import java.util.ArrayList;
import java.util.HashMap;

public class SWSystemData {
    public static HashMap<String, ArrayList<SWSystem>> getAllSystems() {
        HashMap<String, ArrayList<SWSystem>> map = new HashMap<>();
        // Create Web systems
        ArrayList<SWSystem> webList = new ArrayList<>();
        webList.add(createECommercePlatform());
        webList.add(createBankingPortal());
        map.put("Web", webList);
        // Create Mobile systems
        ArrayList<SWSystem> mobileList = new ArrayList<>();
        mobileList.add(createHealthApp());
        map.put("Mobile", mobileList);
        return map;
    }
    private static SWSystem createECommercePlatform() {
        SWSystem s = new SWSystem("ShopSphere", "Web", "3.2.1");
        // ISO 25010: Functional Suitability (QC.FS) --- ISO 25023 metrics
        QualityDimension funcSuit = new QualityDimension("Functional Suitability", "QC.FS", 25);
        funcSuit.addCriterion(new Criterion(
                "Functional Completeness Ratio", // ISO 25023 metric name
                50, "higher", 0, 100, "%")); // Implemented / Planned × 100
        funcSuit.addCriterion(new Criterion(
                "Functional Correctness Ratio",
                50, "higher", 0, 100, "%")); // Correct-output tests / Total tests

        s.addDimension(funcSuit);

// ISO 25010: Reliability (QC.RE) --- ISO 25023 metrics
        QualityDimension reliability = new QualityDimension("Reliability", "QC.RE", 25);
        reliability.addCriterion(new Criterion(
                "Availability Ratio",
                50, "higher", 95, 100, "%")); // Uptime / (Uptime + Downtime) × 100
        reliability.addCriterion(new Criterion(
                "Defect Density",
                50, "lower", 0, 20, "defect/KLOC")); // Defects found / 1000 LOC
        s.addDimension(reliability);
        // ... add remaining quality characteristics
        return s;
    }

    private static SWSystem createBankingPortal() {
        SWSystem s = new SWSystem("SecureBank", "Web", "1.0.0");
        return s;
    }


    private static SWSystem createHealthApp() {
        SWSystem s = new SWSystem("FitLife", "Mobile", "2.1.0");
        return s;
    }
}