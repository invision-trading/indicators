package trade.invision.indicators.indicators.instant;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;

import static java.time.ZoneOffset.UTC;

/**
 * {@link TruncateTo} is an {@link Instant} {@link Indicator} to provide truncated {@link Instant}s. Truncation returns
 * a copy of the original {@link Instant} with fields smaller than the given <code>unit</code> set to zero. For example,
 * truncating with the {@link ChronoUnit#MINUTES} unit will set the seconds and milliseconds to zero.
 */
@NullMarked
public class TruncateTo extends Indicator<Instant> {

    /**
     * Calls {@link #truncateTo(Indicator, ChronoUnit, ZoneId)} with <code>zoneId</code> set to {@link ZoneOffset#UTC}.
     */
    public static TruncateTo truncateTo(final Indicator<Instant> indicator, final ChronoUnit unit) {
        return truncateTo(indicator, unit, UTC);
    }

    /**
     * Gets a {@link TruncateTo}.
     *
     * @param indicator the {@link Indicator}
     * @param unit      the {@link ChronoUnit}
     * @param zoneId    the {@link ZoneId} to perform the operation in
     */
    public static TruncateTo truncateTo(final Indicator<Instant> indicator, final ChronoUnit unit,
            final ZoneId zoneId) {
        return CACHE.get(new CacheKey(indicator, unit, zoneId),
                key -> new TruncateTo(key.indicator, key.unit, key.zoneId));
    }

    private static final Cache<CacheKey, TruncateTo> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Instant> indicator;
        ChronoUnit unit;
        ZoneId zoneId;
    }

    private final Indicator<Instant> indicator;
    private final ChronoUnit unit;
    private final ZoneId zoneId;

    protected TruncateTo(final Indicator<Instant> indicator, final ChronoUnit unit, final ZoneId zoneId) {
        super(indicator.getSeries(), 0);
        this.indicator = indicator;
        this.unit = unit;
        this.zoneId = zoneId;
    }

    @Override
    protected Instant calculate(final long index) {
        return indicator.getValue(index).atZone(zoneId).truncatedTo(unit).toInstant();
    }
}
