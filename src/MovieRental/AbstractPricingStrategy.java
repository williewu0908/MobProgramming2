package MovieRental;

// 抽象類別：實作共通的計價演算法
public abstract class AbstractPricingStrategy implements PricingStrategy {
    private final double basePrice;
    private final int freeDaysThreshold;
    private final double extraPricePerDay;
    private final double pointsPerRental;

    public AbstractPricingStrategy(double basePrice, int freeDaysThreshold, double extraPricePerDay, double pointsPerRental) {
        this.basePrice = basePrice;
        this.freeDaysThreshold = freeDaysThreshold;
        this.extraPricePerDay = extraPricePerDay;
        this.pointsPerRental = pointsPerRental;
    }

    @Override
    public double calculatePrice(int rentalDays) {
        double price = basePrice;
        if (rentalDays > freeDaysThreshold) {
            price += (rentalDays - freeDaysThreshold) * extraPricePerDay;
        }
        return price;
    }

    @Override
    public double calculatePoints(int rentalDays) {
        return pointsPerRental;
    }
}
