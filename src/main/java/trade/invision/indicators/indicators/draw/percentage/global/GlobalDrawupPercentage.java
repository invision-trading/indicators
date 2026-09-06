package trade.invision.indicators.indicators.draw.percentage.global;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.draw.AbstractDrawupDrawdown;
import trade.invision.num.Num;

/**
 * {@link GlobalDrawupPercentage} is a {@link Num} {@link Indicator} to provide the global drawup percentage. This is
 * also known as the maximum drawup (MDU). The percentage is represented as a fractional. For example, a provided value
 * of <code>0.15</code> would represent <code>15%</code>.
 *
 * @see <a href="https://www.investopedia.com/terms/m/maximum-drawdown-mdd.asp">Investopedia</a>
 */
@NullMarked
public class GlobalDrawupPercentage extends AbstractDrawupDrawdown {

    /**
     * @see #globalDrawupPercentage(Indicator)
     */
    public static GlobalDrawupPercentage mdu(final Indicator<Num> indicator) {
        return globalDrawupPercentage(indicator);
    }

    /**
     * Gets a {@link GlobalDrawupPercentage}.
     *
     * @param indicator the {@link Indicator}
     */
    public static GlobalDrawupPercentage globalDrawupPercentage(final Indicator<Num> indicator) {
        return CACHE.get(new CacheKey(indicator), key -> new GlobalDrawupPercentage(key.indicator));
    }

    private static final Cache<CacheKey, GlobalDrawupPercentage> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
    }

    protected GlobalDrawupPercentage(final Indicator<Num> indicator) {
        super(indicator, null, true, true);
    }
}
