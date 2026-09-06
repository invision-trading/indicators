package trade.invision.indicators.indicators.statistical;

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
import static trade.invision.indicators.indicators.operation.unary.NumUnaryOperations.square;

/**
 * {@link RootMeanSquare} is a {@link Num} {@link Indicator} to provide the statistical root-mean-square (RMS) over a
 * <code>length</code> of values.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Root_mean_square">Wikipedia</a>
 */
@NullMarked
public class RootMeanSquare extends Indicator<Num> {

    /**
     * @see #rootMeanSquare(Indicator, int)
     */
    public static RootMeanSquare rms(final Indicator<Num> indicator, final int length) {
        return rootMeanSquare(indicator, length);
    }

    /**
     * Gets a {@link RootMeanSquare}.
     *
     * @param indicator the {@link Indicator}
     * @param length    the number of values to look back at
     */
    public static RootMeanSquare rootMeanSquare(final Indicator<Num> indicator, final int length) {
        return CACHE.get(new CacheKey(indicator, length), key -> new RootMeanSquare(key.indicator, key.length));
    }

    private static final Cache<CacheKey, RootMeanSquare> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
    }

    private final int length;
    private final CumulativeSum squaredSum;

    protected RootMeanSquare(final Indicator<Num> indicator, final int length) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        this.length = length;
        squaredSum = cumulativeSum(square(indicator), length);
    }

    @Override
    protected Num calculate(final long index) {
        return squaredSum.getValue(index).divide(min(index + 1, length)).squareRoot();
    }
}
