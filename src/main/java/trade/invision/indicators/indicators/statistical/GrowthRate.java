package trade.invision.indicators.indicators.statistical;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.previous.PreviousRatio;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static trade.invision.indicators.indicators.previous.PreviousRatio.previousRatio;

/**
 * {@link GrowthRate} is a {@link Num} {@link Indicator} to provide the statistical growth rate (GR) over a
 * <code>length</code> of values. If the provided <code>length</code> represents 1 year (about 251 trading days), this
 * will provide the Compound Annual Growth Rate (CAGR). The percentage is represented as a fractional. For example, a
 * provided value of <code>0.15</code> would represent <code>15%</code>.
 *
 * @see <a href="https://www.investopedia.com/terms/a/annual-return.asp">Investopedia</a>
 */
@NullMarked
public class GrowthRate extends Indicator<Num> {

    /**
     * @see #growthRate(Indicator, int)
     */
    public static GrowthRate gr(final Indicator<Num> indicator, final int length) {
        return growthRate(indicator, length);
    }

    /**
     * Gets a {@link GrowthRate}.
     *
     * @param indicator the {@link Indicator}
     * @param length    the number of values to look back at
     */
    public static GrowthRate growthRate(final Indicator<Num> indicator, final int length) {
        return CACHE.get(new CacheKey(indicator, length), key -> new GrowthRate(key.indicator, key.length));
    }

    private static final Cache<CacheKey, GrowthRate> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
    }

    private final Num exponent;
    private final PreviousRatio previousRatio;

    protected GrowthRate(final Indicator<Num> indicator, final int length) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        exponent = numOf(length).reciprocal();
        previousRatio = previousRatio(indicator, length);
    }

    @Override
    protected Num calculate(final long index) {
        return previousRatio.getValue(index).power(exponent).decrement();
    }
}
