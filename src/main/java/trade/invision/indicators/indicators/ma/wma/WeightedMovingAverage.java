package trade.invision.indicators.indicators.ma.wma;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static java.lang.Math.min;

/**
 * {@link WeightedMovingAverage} is a {@link Num} {@link Indicator} to provide a Weighted Moving Average (WMA) over a
 * <code>length</code> of values. This is similar to Linearly Weighted Moving Average (LWMA), but uses a divisor of
 * <code>(length * (length + 1.0)) / 2.0</code>.
 *
 * @see <a href="https://www.fmlabs.com/reference/default.htm?url=WeightedMA.htm">FM Labs</a>
 */
@NullMarked
public class WeightedMovingAverage extends Indicator<Num> {

    /**
     * @see #weightedMovingAverage(Indicator, int)
     */
    public static WeightedMovingAverage wma(final Indicator<Num> indicator, final int length) {
        return weightedMovingAverage(indicator, length);
    }

    /**
     * Gets a {@link WeightedMovingAverage}.
     *
     * @param indicator the {@link Indicator}
     * @param length    the number of values to look back at
     */
    public static WeightedMovingAverage weightedMovingAverage(final Indicator<Num> indicator, final int length) {
        return CACHE.get(new CacheKey(indicator, length), key -> new WeightedMovingAverage(key.indicator, key.length));
    }

    private static final Cache<CacheKey, WeightedMovingAverage> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
    }

    private final Indicator<Num> indicator;
    private final int length;

    protected WeightedMovingAverage(final Indicator<Num> indicator, final int length) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        this.indicator = indicator.caching();
        this.length = length;
    }

    @Override
    protected Num calculate(final long index) {
        var weightedSum = numOfZero();
        final var loopLength = min(index + 1, length);
        var indicatorIndex = index;
        for (var loopIndex = loopLength; loopIndex > 0; loopIndex--) {
            weightedSum = weightedSum.add(indicator.getValue(indicatorIndex).multiply(loopIndex));
            indicatorIndex--;
        }
        return weightedSum.divide(numOf(loopLength * (loopLength + 1.0)).divide(numOfTwo()));
    }
}
