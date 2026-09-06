package trade.invision.indicators.indicators.volume;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.bar.Volume;
import trade.invision.indicators.indicators.previous.PreviousPercentChange;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

import static trade.invision.indicators.indicators.bar.Volume.volume;

/**
 * {@link VolumePercentChange} is a {@link Num} {@link Indicator} to use {@link PreviousPercentChange} with
 * {@link Volume}. This is also referred to as Rate of Change (ROC) or Momentum. The percentage is represented as a
 * fractional. For example, a provided value of <code>0.15</code> would represent <code>15%</code>.
 */
@NullMarked
public class VolumePercentChange extends PreviousPercentChange {

    /**
     * Calls {@link #volumePricePercentChange(BarSeries, int)} with <code>n</code> set to <code>1</code>.
     */
    public static VolumePercentChange volumePricePercentChange(final BarSeries barSeries) {
        return volumePricePercentChange(barSeries, 1);
    }

    /**
     * Gets a {@link VolumePercentChange}.
     *
     * @param barSeries the {@link BarSeries}
     * @param n         the previous <i>n</i>-th value to look back at
     */
    public static VolumePercentChange volumePricePercentChange(final BarSeries barSeries, final int n) {
        return CACHE.get(new CacheKey(barSeries, n), key -> new VolumePercentChange(key.barSeries, key.n));
    }

    private static final Cache<CacheKey, VolumePercentChange> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        BarSeries barSeries;
        int n;
    }

    protected VolumePercentChange(final BarSeries barSeries, final int n) {
        super(volume(barSeries), n);
    }
}
