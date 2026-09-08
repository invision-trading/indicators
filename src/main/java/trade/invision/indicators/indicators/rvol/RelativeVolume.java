package trade.invision.indicators.indicators.rvol;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.bar.Volume;
import trade.invision.indicators.indicators.ma.MovingAverageSupplier;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static trade.invision.indicators.indicators.bar.Volume.volume;

/**
 * {@link RelativeVolume} is a {@link Num} {@link Indicator} to provide the Relative Volume (RVOL) over a
 * <code>length</code> of {@link Bar}s.
 *
 * @see 
 * <a href="https://chartschool.stockcharts.com/table-of-contents/technical-indicators-and-overlays/technical-indicators/relative-volume-rvol">StockCharts</a>
 */
@NullMarked
public class RelativeVolume extends Indicator<Num> {

    /**
     * @see #relativeVolume(BarSeries, int, MovingAverageSupplier)
     */
    public static RelativeVolume rvol(final BarSeries barSeries, final int length,
            final MovingAverageSupplier movingAverageSupplier) {
        return relativeVolume(barSeries, length, movingAverageSupplier);
    }

    /**
     * Gets a {@link RelativeVolume}.
     *
     * @param barSeries             the {@link BarSeries}
     * @param length                the number of values to look back at
     * @param movingAverageSupplier the {@link MovingAverageSupplier}
     */
    public static RelativeVolume relativeVolume(final BarSeries barSeries, final int length,
            final MovingAverageSupplier movingAverageSupplier) {
        return CACHE.get(new CacheKey(barSeries, length, movingAverageSupplier),
                key -> new RelativeVolume(key.barSeries, key.length, key.movingAverageSupplier));
    }

    private static final Cache<CacheKey, RelativeVolume> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        BarSeries barSeries;
        int length;
        MovingAverageSupplier movingAverageSupplier;
    }

    private final Volume volume;
    private final Indicator<Num> averageVolume;

    protected RelativeVolume(final BarSeries barSeries, final int length,
            final MovingAverageSupplier movingAverageSupplier) {
        super(barSeries, length - 1);
        checkArgument(length > 0, "`length` must be greater than zero");
        volume = volume(barSeries);
        averageVolume = movingAverageSupplier.supply(volume, length);
    }

    @Override
    protected Num calculate(final long index) {
        return volume.getValue(index).divide(averageVolume.getValue(index));
    }
}
