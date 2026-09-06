package trade.invision.indicators.indicators.extrema.global;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.num.Num;

/**
 * {@link GlobalMaximum} is a {@link Num} {@link Indicator} to provide the global maximum extrema (all-time highest
 * value).
 *
 * @see <a href="https://en.wikipedia.org/wiki/Maximum_and_minimum">Wikipedia</a>
 */
@NullMarked
public class GlobalMaximum extends AbstractGlobalExtrema {

    /**
     * Gets a {@link GlobalMaximum}.
     *
     * @param indicator the {@link Indicator}
     */
    public static GlobalMaximum globalMaximum(final Indicator<Num> indicator) {
        return CACHE.get(new CacheKey(indicator), key -> new GlobalMaximum(key.indicator));
    }

    private static final Cache<CacheKey, GlobalMaximum> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
    }

    protected GlobalMaximum(final Indicator<Num> indicator) {
        super(indicator, true);
    }
}
