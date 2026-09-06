package trade.invision.indicators.indicators.vwap;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.ma.MovingAverageSupplier;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static trade.invision.indicators.indicators.vwap.VolumeWeightedAveragePrice.volumeWeightedAveragePrice;

/**
 * {@link MovingVolumeWeightedAveragePrice} is a {@link Num} {@link Indicator} to provide a Moving Volume-Weighted
 * Average Price (MVWAP) over a <code>length</code> of {@link Bar}s.
 *
 * @see <a href="https://www.investopedia.com/articles/trading/11/trading-with-vwap-mvwap.asp">Investopedia</a>
 */
@NullMarked
public class MovingVolumeWeightedAveragePrice extends Indicator<Num> {

    /**
     * @see #movingVolumeWeightedAveragePrice(BarSeries, int, MovingAverageSupplier)
     */
    public static MovingVolumeWeightedAveragePrice mvwap(final BarSeries barSeries, final int length,
            final MovingAverageSupplier movingAverageSupplier) {
        return movingVolumeWeightedAveragePrice(barSeries, length, movingAverageSupplier);
    }

    /**
     * Gets a {@link MovingVolumeWeightedAveragePrice}.
     *
     * @param barSeries             the {@link BarSeries}
     * @param length                the number of values to look back at
     * @param movingAverageSupplier the {@link MovingAverageSupplier}
     */
    public static MovingVolumeWeightedAveragePrice movingVolumeWeightedAveragePrice(final BarSeries barSeries, final int length,
            final MovingAverageSupplier movingAverageSupplier) {
        return CACHE.get(new CacheKey(barSeries, length, movingAverageSupplier),
                key -> new MovingVolumeWeightedAveragePrice(key.barSeries, key.length, key.movingAverageSupplier));
    }

    private static final Cache<CacheKey, MovingVolumeWeightedAveragePrice> CACHE =
            Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        BarSeries barSeries;
        int length;
        MovingAverageSupplier movingAverageSupplier;
    }

    private final Indicator<Num> averagingIndicator;

    protected MovingVolumeWeightedAveragePrice(final BarSeries barSeries, final int length,
            final MovingAverageSupplier movingAverageSupplier) {
        super(barSeries, length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        averagingIndicator = movingAverageSupplier.supply(volumeWeightedAveragePrice(barSeries, length), length);
    }

    @Override
    protected Num calculate(final long index) {
        return averagingIndicator.getValue(index);
    }
}
