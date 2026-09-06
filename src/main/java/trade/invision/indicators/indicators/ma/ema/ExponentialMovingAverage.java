package trade.invision.indicators.indicators.ma.ema;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.num.Num;

/**
 * {@link ExponentialMovingAverage} is a {@link Num} {@link Indicator} to provide an Exponential Moving Average (EMA)
 * over a <code>length</code> of values.
 *
 * @see <a href="https://www.investopedia.com/terms/e/ema.asp">Investopedia</a>
 */
@NullMarked
public class ExponentialMovingAverage extends AbstractExponentialMovingAverage {

    /**
     * @see #exponentialMovingAverage(Indicator, int)
     */
    public static ExponentialMovingAverage ema(final Indicator<Num> indicator, final int length) {
        return exponentialMovingAverage(indicator, length);
    }

    /**
     * Calls {@link #exponentialMovingAverage(Indicator, int, Num)} with <code>smoothing</code> set to <code>2</code>.
     */
    public static ExponentialMovingAverage exponentialMovingAverage(final Indicator<Num> indicator, final int length) {
        return exponentialMovingAverage(indicator, length, indicator.getSeries().getNumFactory().two());
    }

    /**
     * @see #exponentialMovingAverage(Indicator, int, Num)
     */
    public static ExponentialMovingAverage ema(final Indicator<Num> indicator, final int length, final Num smoothing) {
        return exponentialMovingAverage(indicator, length, smoothing);
    }

    /**
     * Gets a {@link ExponentialMovingAverage}.
     *
     * @param indicator the {@link Indicator}
     * @param length    the number of values to look back at
     * @param smoothing the smoothing factor (typically 2)
     */
    public static ExponentialMovingAverage exponentialMovingAverage(final Indicator<Num> indicator, final int length,
            final Num smoothing) {
        return new ExponentialMovingAverage(indicator, length, smoothing);
    }

    protected ExponentialMovingAverage(final Indicator<Num> indicator, final int length, final Num smoothing) {
        super(indicator, length, smoothing.divide(length + 1));
    }
}
