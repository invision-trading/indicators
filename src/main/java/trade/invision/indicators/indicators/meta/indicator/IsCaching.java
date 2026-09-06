package trade.invision.indicators.indicators.meta.indicator;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachingIndicator;
import trade.invision.indicators.indicators.Indicator;

/**
 * {@link IsCaching} is a {@link Boolean} {@link Indicator} to check if the given {@link Indicator}
 * {@link #isCaching()}.
 */
@NullMarked
public class IsCaching extends CachingIndicator<Boolean> { // Cache so same `index` yields same result

    /**
     * Gets a {@link IsCaching}.
     *
     * @param indicator the {@link Indicator}
     */
    public static IsCaching isCaching(final Indicator<?> indicator) {
        return CACHE.get(new CacheKey(indicator), key -> new IsCaching(key.indicator));
    }

    private static final Cache<CacheKey, IsCaching> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<?> indicator;
    }

    private final Indicator<?> indicator;

    protected IsCaching(final Indicator<?> indicator) {
        super(indicator.getSeries(), 0);
        this.indicator = indicator;
    }

    @Override
    protected Boolean calculate(final long index) {
        return indicator.isCaching();
    }
}
