public class Criterion {

    private String name;
    private double weight;
    private String direction;
    private double minValue;
    private double maxValue;
    private String unit;
    private double measuredValue;


    public Criterion(String name, double weight, String direction, double minValue, double maxValue, String unit) {
        this.name = name;
        this.weight = weight;
        this.direction = direction;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.unit = unit;
        this.measuredValue = 0;

    }

    public double calculateScore() {

        double score = 0.0;
        double valueToUse = Math.max(minValue, Math.min(maxValue, measuredValue));

        if (direction.equalsIgnoreCase("higher")) {
            score = 1.0 + ((valueToUse - minValue) / (maxValue - minValue)) * 4.0;
        }

        else if (direction.equalsIgnoreCase("lower")) {
            score = 5.0 - ((valueToUse - minValue) / (maxValue - minValue)) * 4.0;
        }

        score = Math.max(1.0, Math.min(5.0, score));
        score = Math.round(score * 2.0) / 2.0;
        return score;

    }

    public void setMeasuredValue(double measuredValue) {
        this.measuredValue = measuredValue;
    }

    public double getMeasuredValue() {
        return measuredValue;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public String getUnit() {
        return unit;
    }

    public String getDirection() {
        return direction;
    }



}
