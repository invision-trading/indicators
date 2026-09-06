package trade.invision.indicators.indicators.draw.percentage.global;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.draw.AbstractDrawupDrawdown;
import trade.invision.num.Num;

/**
 * {@link GlobalDrawdownPercentage} is a {@link Num} {@link Indicator} to provide the global drawdown percentage. This
 * is also known as the maximum drawdown (MDD). The percentage is represented as a fractional. For example, a provided
 * value of <code>0.15</code> would represent <code>15%</code>.
 *
 * @see <a href="https://www.investopedia.com/terms/m/maximum-drawdown-mdd.asp">Investopedia</a>
 */
@NullMarked
public class GlobalDrawdownPercentage extends AbstractDrawupDrawdown {

    /**
     * @see #globalDrawdownPercentage(Indicator)
     */
    public static GlobalDrawdownPercentage mdd(final Indicator<Num> indicator) {
        return globalDrawdownPercentage(indicator);
    }

    /**
     * Gets a {@link GlobalDrawdownPercentage}.
     *
     * @param indicator the {@link Indicator}
     */
    public static GlobalDrawdownPercentage globalDrawdownPercentage(final Indicator<Num> indicator) {
        return CACHE.get(new CacheKey(indicator), key -> new GlobalDrawdownPercentage(key.indicator));
    }

    private static final Cache<CacheKey, GlobalDrawdownPercentage> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
    }

    protected GlobalDrawdownPercentage(final Indicator<Num> indicator) {
        super(indicator, null, false, true);
    }
}
