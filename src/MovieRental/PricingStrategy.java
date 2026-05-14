package MovieRental;

// Strategy 介面：定義所有計費策略必須實作的契約
public interface PricingStrategy {
    double calculatePrice(int rentalDays);
    double calculatePoints(int rentalDays);
}
