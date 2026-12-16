package mis.javafxtemp;

public class Temperature {

    private double C;

    public Temperature(double C) {
        this.C = C;
    }
    
    public double getF() {
        return C * (9.0 / 5.0) + 32.0;
    }
    
    public String getresult() {
        if (C < 15) {
            return "冷";
        } else if (C < 27) {
            return "舒適";
        } else {
            return "熱";
        }
    }
}