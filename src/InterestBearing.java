// Marks accounts that calculate interest and keeps that behaviour consistent.
public interface InterestBearing
{
    double calculateInterest();
    void applyMonthlyInterest();
}
