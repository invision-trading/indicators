package trade.invision.indicators.indicators.ui;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static java.lang.Math.max;

/**
 * {@link UlcerIndex} is a {@link Num} {@link Indicator} to provide the Ulcer Index (UI) over a <code>length</code> of
 * values.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Ulcer_index">Wikipedia</a>
 */
@NullMarked
public class UlcerIndex extends Indicator<Num> {

    /**
     * @see #ulcerIndex(Indicator, int)
     */
    public static UlcerIndex ui(final Indicator<Num> indicator, final int length) {
        return ulcerIndex(indicator, length);
    }

    /**
     * Gets a {@link UlcerIndex}.
     *
     * @param indicator the {@link Indicator}
     * @param length    the number of values to look back at
     */
    public static UlcerIndex ulcerIndex(final Indicator<Num> indicator, final int length) {
        return CACHE.get(new CacheKey(indicator, length), key -> new UlcerIndex(key.indicator, key.length));
    }

    private static final Cache<CacheKey, UlcerIndex> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
    }

    private final Indicator<Num> indicator;
    private final int length;

    protected UlcerIndex(final Indicator<Num> indicator, final int length) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        this.indicator = indicator;
        this.length = length;
    }

    @Override
    protected Num calculate(final long index) {
        final var startIndex = max(0, index - length + 1);
        final var observations = index - startIndex + 1;
        Num highestValue = null;
        var meanSquare = numOfZero();
        for (var indicatorIndex = startIndex + 1; indicatorIndex <= index; indicatorIndex++) {
            final var value = indicator.getValue(indicatorIndex);
            if (highestValue == null || value.isGreaterThan(highestValue)) {
                highestValue = value;
            }
            meanSquare = meanSquare.add(value.divide(highestValue).decrement().multiply(numOfHundred())).square();
        }
        return meanSquare.divide(observations).squareRoot();
    }
}
