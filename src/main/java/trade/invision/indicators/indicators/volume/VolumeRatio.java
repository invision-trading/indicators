package trade.invision.indicators.indicators.volume;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.bar.Volume;
import trade.invision.indicators.indicators.previous.PreviousRatio;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

import static trade.invision.indicators.indicators.bar.Volume.volume;

/**
 * {@link VolumeRatio} is a {@link Num} {@link Indicator} to use {@link PreviousRatio} with {@link Volume}.
 */
@NullMarked
public class VolumeRatio extends PreviousRatio {

    /**
     * Calls {@link #volumePriceRatio(BarSeries, int)} with <code>n</code> set to <code>1</code>.
     */
    public static VolumeRatio volumePriceRatio(final BarSeries barSeries) {
        return volumePriceRatio(barSeries, 1);
    }

    /**
     * Gets a {@link VolumeRatio}.
     *
     * @param barSeries the {@link BarSeries}
     * @param n         the previous <i>n</i>-th value to look back at
     */
    public static VolumeRatio volumePriceRatio(final BarSeries barSeries, final int n) {
        return CACHE.get(new CacheKey(barSeries, n), key -> new VolumeRatio(key.barSeries, key.n));
    }

    private static final Cache<CacheKey, VolumeRatio> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        BarSeries barSeries;
        int n;
    }

    protected VolumeRatio(final BarSeries barSeries, final int n) {
        super(volume(barSeries), n);
    }
}
