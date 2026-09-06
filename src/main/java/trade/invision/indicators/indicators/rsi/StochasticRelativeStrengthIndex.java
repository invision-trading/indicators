package trade.invision.indicators.indicators.rsi;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.extrema.local.LocalMaximum;
import trade.invision.indicators.indicators.extrema.local.LocalMinimum;
import trade.invision.indicators.indicators.ma.MovingAverageSupplier;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static trade.invision.indicators.indicators.extrema.local.LocalMaximum.localMaximum;
import static trade.invision.indicators.indicators.extrema.local.LocalMinimum.localMinimum;
import static trade.invision.indicators.indicators.rsi.RelativeStrengthIndex.relativeStrengthIndex;

/**
 * {@link StochasticRelativeStrengthIndex} is a {@link Num} {@link Indicator} to provide the Stochastic Relative
 * Strength Index (StochRSI) over a <code>length</code> of values.
 *
 * @see <a href="https://www.investopedia.com/terms/s/stochrsi.asp">Investopedia</a>
 */
@NullMarked
public class StochasticRelativeStrengthIndex extends Indicator<Num> {

    /**
     * @see #stochasticRelativeStrengthIndex(Indicator, int, MovingAverageSupplier)
     */
    public static StochasticRelativeStrengthIndex stochrsi(final Indicator<Num> indicator, final int length,
            final MovingAverageSupplier movingAverageSupplier) {
        return stochasticRelativeStrengthIndex(indicator, length, movingAverageSupplier);
    }

    /**
     * Gets a {@link StochasticRelativeStrengthIndex}.
     *
     * @param indicator             the {@link Indicator}
     * @param length                the number of values to look back at
     * @param movingAverageSupplier the {@link MovingAverageSupplier}
     */
    public static StochasticRelativeStrengthIndex stochasticRelativeStrengthIndex(final Indicator<Num> indicator, final int length,
            final MovingAverageSupplier movingAverageSupplier) {
        return CACHE.get(new CacheKey(indicator, length, movingAverageSupplier),
                key -> new StochasticRelativeStrengthIndex(key.indicator, key.length, key.movingAverageSupplier));
    }

    private static final Cache<CacheKey, StochasticRelativeStrengthIndex> CACHE =
            Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
        MovingAverageSupplier movingAverageSupplier;
    }

    private final RelativeStrengthIndex rsi;
    private final LocalMinimum minRsi;
    private final LocalMaximum maxRsi;

    protected StochasticRelativeStrengthIndex(final Indicator<Num> indicator, final int length,
            final MovingAverageSupplier movingAverageSupplier) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        rsi = relativeStrengthIndex(indicator, length, movingAverageSupplier);
        minRsi = localMinimum(rsi, length);
        maxRsi = localMaximum(rsi, length);
    }

    @Override
    protected Num calculate(final long index) {
        final var minRsiValue = minRsi.getValue(index);
        final var maxRsiValue = maxRsi.getValue(index);
        return rsi.getValue(index).subtract(minRsiValue).divide(maxRsiValue.subtract(minRsiValue));
    }
}
