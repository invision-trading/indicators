package trade.invision.indicators.indicators.chaikin;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.ad.AccumulationDistribution;
import trade.invision.indicators.indicators.ma.ema.ExponentialMovingAverage;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static java.lang.Math.max;
import static trade.invision.indicators.indicators.ad.AccumulationDistribution.accumulationDistribution;
import static trade.invision.indicators.indicators.ma.ema.ExponentialMovingAverage.exponentialMovingAverage;

/**
 * {@link ChaikinOscillator} is a {@link Num} {@link Indicator} to provide the Chaikin Oscillator (CO) over a
 * <code>shortEmaLength</code> and <code>longEmaLength</code> of {@link Bar}s.
 *
 * @see <a href="https://www.fmlabs.com/reference/default.htm?url=ChaikinOscillator.htm">FM Labs</a>
 */
@NullMarked
public class ChaikinOscillator extends Indicator<Num> {

    /**
     * @see #chaikinOscillator(BarSeries, int, int, Num)
     */
    public static ChaikinOscillator co(final BarSeries barSeries, final int shortEmaLength, final int longEmaLength,
            final Num smoothing) {
        return chaikinOscillator(barSeries, shortEmaLength, longEmaLength, smoothing);
    }

    /**
     * Gets a {@link ChaikinOscillator}.
     *
     * @param barSeries      the {@link BarSeries}
     * @param shortEmaLength the length of the short EMA (typically 3)
     * @param longEmaLength  the length of the long EMA (typically 10)
     * @param smoothing      the smoothing factor for the EMA (typically 2)
     */
    public static ChaikinOscillator chaikinOscillator(final BarSeries barSeries, final int shortEmaLength,
            final int longEmaLength, final Num smoothing) {
        return CACHE.get(new CacheKey(barSeries, shortEmaLength, longEmaLength, smoothing),
                key -> new ChaikinOscillator(key.barSeries, key.shortEmaLength, key.longEmaLength, key.smoothing));
    }

    private static final Cache<CacheKey, ChaikinOscillator> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        BarSeries barSeries;
        int shortEmaLength;
        int longEmaLength;
        Num smoothing;
    }

    private final AccumulationDistribution ad;
    private final ExponentialMovingAverage emaShort;
    private final ExponentialMovingAverage emaLong;

    protected ChaikinOscillator(final BarSeries barSeries, final int shortEmaLength, final int longEmaLength,
            final Num smoothing) {
        super(barSeries, max(shortEmaLength, longEmaLength));
        checkArgument(shortEmaLength > 0, "`shortEmaLength` must be greater than zero");
        checkArgument(longEmaLength > 0, "`longEmaLength` must be greater than zero");
        ad = accumulationDistribution(barSeries);
        emaShort = exponentialMovingAverage(ad, shortEmaLength, smoothing);
        emaLong = exponentialMovingAverage(ad, longEmaLength, smoothing);
    }

    @Override
    protected Num calculate(final long index) {
        return emaShort.getValue(index).subtract(emaLong.getValue(index));
    }
}
