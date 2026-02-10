public class PartTimeStudent extends Student {

    private int hours;
    private double ratePerHour;

    public PartTimeStudent(int id, String firstName, String lastName, int hours, double ratePerHour) {
        super(id, firstName, lastName);
        this.hours = hours;
        this.ratePerHour = ratePerHour;
    }

    @Override
    public double calculateFee() {
        return hours * ratePerHour;
    }

    public int getHours() { return hours; }
    public double getRatePerHour() { return ratePerHour; }
}
