package trade.invision.indicators.indicators.draw.difference.local;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.draw.AbstractDrawupDrawdown;
import trade.invision.num.Num;

/**
 * {@link LocalDrawupDifference} is a {@link Num} {@link Indicator} to provide the local drawup difference. This is
 * similar to the local drawup percentage (MDD), but instead of providing a percentage, this provides a difference
 * (subtraction).
 *
 * @see <a href="https://www.investopedia.com/terms/d/drawdown.asp">Investopedia</a>
 */
@NullMarked
public class LocalDrawupDifference extends AbstractDrawupDrawdown {

    /**
     * Gets a {@link LocalDrawupDifference}.
     *
     * @param indicator the {@link Indicator}
     * @param length    the number of values to look back at
     */
    public static LocalDrawupDifference localDrawupDifference(final Indicator<Num> indicator, final int length) {
        return CACHE.get(new CacheKey(indicator, length), key -> new LocalDrawupDifference(key.indicator, key.length));
    }

    private static final Cache<CacheKey, LocalDrawupDifference> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
    }

    protected LocalDrawupDifference(final Indicator<Num> indicator, final int length) {
        super(indicator, length, true, false);
    }
}
