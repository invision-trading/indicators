package trade.invision.indicators.indicators.movingaverage.leastsquares;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.statistical.linearregression.LinearRegressionResultType;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static trade.invision.indicators.indicators.statistical.linearregression.LinearRegression.linearRegressionNextY;

/**
 * {@link PredictiveLeastSquaresMovingAverage} is a {@link Num} {@link Indicator} to provide a predictive Least Squares
 * Moving Average (PLSMA) over a <code>length</code> of values. This is the same as {@link LeastSquaresMovingAverage},
 * but with {@link LinearRegressionResultType#NEXT_Y}.
 *
 * @see <a href="https://www.fmlabs.com/reference/default.htm?url=LstSqrMA.htm">FM Labs</a>
 */
@NullMarked
public class PredictiveLeastSquaresMovingAverage extends Indicator<Num> {

    /**
     * Gets a {@link PredictiveLeastSquaresMovingAverage}.
     *
     * @param indicator the {@link Indicator}
     * @param length    the number of values to look back at
     */
    public static PredictiveLeastSquaresMovingAverage predictiveLeastSquaresMovingAverage(
            final Indicator<Num> indicator, final int length) {
        return CACHE.get(new CacheKey(indicator, length),
                key -> new PredictiveLeastSquaresMovingAverage(key.indicator, key.length));
    }

    private static final Cache<CacheKey, PredictiveLeastSquaresMovingAverage>
            CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
    }

    private final Indicator<Num> linearRegressionNextY;

    protected PredictiveLeastSquaresMovingAverage(final Indicator<Num> indicator, final int length) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero");
        linearRegressionNextY = linearRegressionNextY(indicator, length);
    }

    @Override
    protected Num calculate(final long index) {
        return linearRegressionNextY.getValue(index);
    }
}
