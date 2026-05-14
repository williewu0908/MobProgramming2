package MovieRental;

// 新片計費策略
public class NewMoviePricing extends AbstractPricingStrategy {
    public NewMoviePricing() {
        // 新片：$3/天。積點：2.0
        // basePrice: 0.0, freeDaysThreshold: 0, extraPricePerDay: 3.0, points: 2.0
        super(0.0, 0, 3.0, 2.0);
    }
}
