package trade.invision.indicators.indicators.ma.sma;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.cumulative.CumulativeSum;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static java.lang.Math.min;
import static trade.invision.indicators.indicators.cumulative.CumulativeSum.cumulativeSum;

/**
 * {@link SimpleMovingAverage} is a {@link Num} {@link Indicator} to provide a Simple Moving Average (SMA) over a
 * <code>length</code> of values.
 *
 * @see <a href="https://www.investopedia.com/terms/s/sma.asp">Investopedia</a>
 */
@NullMarked
public class SimpleMovingAverage extends Indicator<Num> {

    /**
     * @see #simpleMovingAverage(Indicator, int)
     */
    public static SimpleMovingAverage sma(final Indicator<Num> indicator, final int length) {
        return simpleMovingAverage(indicator, length);
    }

    /**
     * Gets a {@link SimpleMovingAverage}.
     *
     * @param indicator the {@link Indicator}
     * @param length    the number of values to look back at
     */
    public static SimpleMovingAverage simpleMovingAverage(final Indicator<Num> indicator, final int length) {
        return CACHE.get(new CacheKey(indicator, length), key -> new SimpleMovingAverage(key.indicator, key.length));
    }

    private static final Cache<CacheKey, SimpleMovingAverage> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
    }

    private final int length;
    private final CumulativeSum sum;

    protected SimpleMovingAverage(final Indicator<Num> indicator, final int length) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        this.length = length;
        sum = cumulativeSum(indicator, length);
    }

    @Override
    protected Num calculate(final long index) {
        return sum.getValue(index).divide(min(index + 1, length));
    }
}
