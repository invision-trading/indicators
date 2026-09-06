package trade.invision.indicators.indicators.meta.series;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachingIndicator;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.Series;
import trade.invision.num.Num;

/**
 * {@link GetStartIndex} is a {@link Num} {@link Indicator} to provide the {@link Series#getStartIndex()} of the given
 * {@link Series}.
 */
@NullMarked
public class GetStartIndex extends CachingIndicator<Num> { // Cache so same `index` yields same result

    /**
     * Gets a {@link GetStartIndex}.
     *
     * @param series the {@link #getSeries()}
     */
    public static GetStartIndex getStartIndex(final Series<?> series) {
        return CACHE.get(new CacheKey(series), key -> new GetStartIndex(key.series));
    }

    private static final Cache<CacheKey, GetStartIndex> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Series<?> series;
    }

    protected GetStartIndex(final Series<?> series) {
        super(series, 0);
    }

    @Override
    protected Num calculate(final long index) {
        return numOf(series.getStartIndex());
    }
}
