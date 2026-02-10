public class FullTimeStudent extends Student {

    private double annualFee;

    public FullTimeStudent(int id, String firstName, String lastName, double annualFee) {
        super(id, firstName, lastName);
        this.annualFee = annualFee;
    }

    @Override
    public double calculateFee() {
        return annualFee;
    }

    public double getAnnualFee() {
        return annualFee;
    }
}
