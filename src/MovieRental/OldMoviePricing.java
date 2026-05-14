package MovieRental;

// 舊片計費策略
public class OldMoviePricing extends AbstractPricingStrategy {
    public OldMoviePricing() {
        // 舊片：首2天 $2.0，超過每天加 $1.5。積點：1.0
        super(2.0, 2, 1.5, 1.0);
    }
}
