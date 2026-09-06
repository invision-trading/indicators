package trade.invision.indicators.indicators.extrema.local;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.num.Num;

/**
 * {@link LocalMinimum} is a {@link Num} {@link Indicator} to provide the local minimum extrema (lowest value) over a
 * <code>length</code> of values.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Maximum_and_minimum">Wikipedia</a>
 */
@NullMarked
public class LocalMinimum extends AbstractLocalExtrema {

    /**
     * Gets a {@link LocalMinimum}.
     *
     * @param indicator the {@link Indicator}
     * @param length    the number of values to look back at
     */
    public static LocalMinimum localMinimum(final Indicator<Num> indicator, final int length) {
        return CACHE.get(new CacheKey(indicator, length), key -> new LocalMinimum(key.indicator, key.length));
    }

    private static final Cache<CacheKey, LocalMinimum> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
    }

    protected LocalMinimum(final Indicator<Num> indicator, final int length) {
        super(indicator, length, false);
    }
}
