package trade.invision.indicators.indicators.cumulative;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static java.lang.Math.max;

/**
 * {@link CumulativeProduct} is a {@link Num} {@link Indicator} to provide the cumulative product (multiplication) over
 * a <code>length</code> of values. This is also known as a running product. In mathematical notation, this is denoted
 * by a capital pi.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Multiplication#Capital_pi_notation">Wikipedia</a>
 */
@NullMarked
public class CumulativeProduct extends Indicator<Num> {

    /**
     * @see #cumulativeProduct(Indicator, int)
     */
    public static CumulativeProduct multiplication(final Indicator<Num> indicator, final int length) {
        return cumulativeProduct(indicator, length);
    }

    /**
     * Gets a {@link CumulativeProduct}.
     *
     * @param indicator the {@link Num} {@link Indicator}
     * @param length    the number of values to multiply over
     */
    public static CumulativeProduct cumulativeProduct(final Indicator<Num> indicator, final int length) {
        return CACHE.get(new CacheKey(indicator, length), key -> new CumulativeProduct(key.indicator, key.length));
    }

    private static final Cache<CacheKey, CumulativeProduct> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
    }

    private final Indicator<Num> indicator;
    private final int length;

    protected CumulativeProduct(final Indicator<Num> indicator, final int length) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        this.indicator = indicator.caching();
        this.length = length;
    }

    @Override
    protected Num calculate(final long index) {
        var product = numOfOne();
        for (var productIndex = max(0, index - length + 1); productIndex <= index; productIndex++) {
            product = product.multiply(indicator.getValue(productIndex));
        }
        return product;
    }
}
