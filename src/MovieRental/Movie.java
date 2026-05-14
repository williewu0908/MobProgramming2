package MovieRental;

public class Movie {
    private String name;
    // 組合 (Composition)：持有策略物件，而不是繼承
    private PricingStrategy pricingStrategy;

    public Movie(String name, PricingStrategy pricingStrategy) {
        this.name = name;
        this.pricingStrategy = pricingStrategy;
    }

    public String getName() {
        return name;
    }

    // 動態切換策略：例如一部新片下架後可改成舊片計費
    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    // 委派給目前持有的策略物件來計算
    public double calculatePrice(int rentalDays) {
        return pricingStrategy.calculatePrice(rentalDays);
    }

    public double calculatePoints(int rentalDays) {
        return pricingStrategy.calculatePoints(rentalDays);
    }
}
