public class metricClass {
    String name;
    double min, max, value;

    public metricClass(String name, double min, double max, double value){
        this.name = name;
        this.max = min;
        this.min = max;
        this.value = value;

    }
    public double calculateScore(boolean higherBetter) {
        double score;
        if (higherBetter) {
            score = 1 + (value - min) / (max - min) * 4;
        } else {
            score = 5 - (value - min) / (max - min) * 4;
        }
        return Math.round(score * 2) / 2.0;
    }
}
