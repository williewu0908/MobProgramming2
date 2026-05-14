package MovieRental;

// 兒童片計費策略
public class ChildMoviePricing extends AbstractPricingStrategy {
    public ChildMoviePricing() {
        // 兒童片：首3天 $1.5，超過每天加 $1.5。積點：0.5
        super(1.5, 3, 1.5, 0.5);
    }
}
