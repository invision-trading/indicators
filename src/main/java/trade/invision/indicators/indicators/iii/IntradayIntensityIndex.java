package trade.invision.indicators.indicators.iii;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

/**
 * {@link IntradayIntensityIndex} is a {@link Num} {@link Indicator} to provide the Intraday Intensity Index (III) of a
 * {@link Bar}.
 *
 * @see <a href="https://www.investopedia.com/terms/i/intradayintensityindex.asp">Investopedia</a>
 */
@NullMarked
public class IntradayIntensityIndex extends Indicator<Num> {

    /**
     * @see #intradayIntensityIndex(BarSeries)
     */
    public static IntradayIntensityIndex iii(final BarSeries barSeries) {
        return intradayIntensityIndex(barSeries);
    }

    /**
     * Gets a {@link IntradayIntensityIndex}.
     *
     * @param barSeries the {@link BarSeries}
     */
    public static IntradayIntensityIndex intradayIntensityIndex(final BarSeries barSeries) {
        return CACHE.get(new CacheKey(barSeries), key -> new IntradayIntensityIndex(key.barSeries));
    }

    private static final Cache<CacheKey, IntradayIntensityIndex> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        BarSeries barSeries;
    }

    private final BarSeries barSeries;

    protected IntradayIntensityIndex(final BarSeries barSeries) {
        super(barSeries, 0);
        this.barSeries = barSeries;
    }

    @Override
    protected Num calculate(final long index) {
        final var bar = barSeries.get(index);
        final var close = bar.getClose();
        final var high = bar.getHigh();
        final var low = bar.getLow();
        final var volume = bar.getVolume();
        return numOfTwo().multiply(close).subtract(high).subtract(low).divide(high.subtract(low).multiply(volume));
    }
}
