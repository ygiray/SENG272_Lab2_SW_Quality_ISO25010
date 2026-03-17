import java.util.ArrayList;

public class SWSystem {
    private String name;
    private String category;
    private String version;
    private ArrayList<QualityDimension> dimensions;


    public SWSystem(String name, String category, String version) {
        this.name = name;
        this.category = category;
        this.version = version;
        this.dimensions = new ArrayList<>();
    }


    public void addDimension(QualityDimension qd) {
        this.dimensions.add(qd);
    }


    public double calculateOverallScore() {
        if (dimensions.isEmpty()) return 0.0;

        double totalWeightedScore = 0.0;
        double totalWeight = 0.0;

        for (QualityDimension qd : dimensions) {
            double dimScore = qd.calculateDimensionScore();
            double dimWeight = qd.getWeight();

            totalWeightedScore += (dimScore * dimWeight);
            totalWeight += dimWeight;
        }

        if (totalWeight == 0) return 0.0;


        double finalScore = totalWeightedScore / totalWeight;
        return Math.round(finalScore * 2.0) / 2.0;
    }


    public String getOverallQualityLabel() {
        double score = calculateOverallScore();
        if (score >= 4.5) return "Excellent Quality";
        if (score >= 3.5) return "Good Quality";
        if (score >= 2.5) return "Needs Improvement";
        return "Poor Quality";
    }


    public QualityDimension findWeakestDimension() {
        if (dimensions.isEmpty()) return null;

        QualityDimension weakest = dimensions.get(0);
        double lowestScore = weakest.calculateDimensionScore();

        for (QualityDimension qd : dimensions) {
            double currentScore = qd.calculateDimensionScore();
            if (currentScore < lowestScore) {
                lowestScore = currentScore;
                weakest = qd;
            }
        }
        return weakest;
    }


    public void printReport() {
        System.out.println("========================================================");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.println("System: " + name + " v" + version + " (" + category + ")");
        System.out.println("=====================================================");


        for (QualityDimension qd : dimensions) {
            System.out.println("\n--- " + qd.getName() + " [" + qd.getIsoCode() + "] (Weight: " + (int)qd.getWeight() + ") ---");


            for (Criterion c : qd.getCriteria()) {
                String directionText = c.getDirection().equalsIgnoreCase("higher") ? "Higher is better" : "Lower is better";
                System.out.printf("- %s: %.1f %s -> Score: %.1f (%s)\n",
                        c.getName(), c.getMeasuredValue(), c.getUnit(), c.calculateScore(), directionText);
            }

            System.out.printf(">> Dimension Score: %.1f/5 [%s]\n", qd.calculateDimensionScore(), qd.getQualityLabel());
        }

        System.out.println("\n===================================================");
        System.out.printf("OVERALL QUALITY SCORE: %.1f/5 [%s]\n", calculateOverallScore(), getOverallQualityLabel());

        QualityDimension weakest = findWeakestDimension();
        if (weakest != null) {
            System.out.println("\nGAP ANALYSIS (ISO/IEC 25010)");
            System.out.println("- Weakest Characteristic: " + weakest.getName() + " [" + weakest.getIsoCode() + "]");
            System.out.printf("- Score: %.1f/5 | Gap: %.1f\n", weakest.calculateDimensionScore(), weakest.getQualityGap());
            System.out.println("- Level: " + weakest.getQualityLabel());
            System.out.println(">> This characteristic requires the most improvement.");
        }
        System.out.println("====================================================\n");
    }


    public String getName() {
        return name;
    }
    public String getCategory() {
        return category;
    }
    public String getVersion() {
        return version;
    }




    public ArrayList<QualityDimension> getDimensions() {
        return dimensions;
    }


}