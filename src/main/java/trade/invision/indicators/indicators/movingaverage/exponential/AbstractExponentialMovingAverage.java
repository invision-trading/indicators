package trade.invision.indicators.indicators.movingaverage.exponential;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.RecursiveIndicator;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;

/**
 * {@link AbstractExponentialMovingAverage} is an abstract {@link Num} {@link Indicator} for an Exponential Moving
 * Average (EMA).
 */
@NullMarked
abstract class AbstractExponentialMovingAverage extends RecursiveIndicator<Num> {

    private final Indicator<Num> indicator;
    private final Num multiplier;

    /**
     * Instantiates a new {@link AbstractExponentialMovingAverage}.
     *
     * @param indicator  the {@link Indicator}
     * @param length     the number of values to look back at
     * @param multiplier the multiplier
     */
    protected AbstractExponentialMovingAverage(final Indicator<Num> indicator, final int length, final Num multiplier) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero");
        this.indicator = indicator;
        this.multiplier = multiplier;
    }

    @Override
    protected Num calculate(final long index) {
        if (index == 0) {
            return indicator.getValue(0);
        }
        final var previousValue = getValue(index - 1);
        return indicator.getValue(index).subtract(previousValue).multiply(multiplier).add(previousValue);
    }
}
