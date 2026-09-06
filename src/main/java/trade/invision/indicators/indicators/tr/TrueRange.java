package trade.invision.indicators.indicators.tr;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

/**
 * {@link TrueRange} is a {@link Num} {@link Indicator} to provide the True Range (TR) of a {@link Bar}.
 *
 * @see <a href="https://www.investopedia.com/terms/a/atr.asp">Investopedia</a>
 */
@NullMarked
public class TrueRange extends Indicator<Num> {

    /**
     * @see #trueRange(BarSeries)
     */
    public static TrueRange tr(final BarSeries barSeries) {
        return trueRange(barSeries);
    }

    /**
     * Gets a {@link TrueRange}.
     *
     * @param barSeries the {@link BarSeries}
     */
    public static TrueRange trueRange(final BarSeries barSeries) {
        return CACHE.get(new CacheKey(barSeries), key -> new TrueRange(key.barSeries));
    }

    private static final Cache<CacheKey, TrueRange> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        BarSeries barSeries;
    }

    private final BarSeries barSeries;

    protected TrueRange(final BarSeries barSeries) {
        super(barSeries, 1);
        this.barSeries = barSeries;
    }

    @Override
    protected Num calculate(final long index) {
        final var currentBar = barSeries.get(index);
        final var hl = currentBar.getHigh().subtract(currentBar.getLow()).absoluteValue();
        if (index == 0) {
            return hl;
        }
        final var previousBar = barSeries.get(index - 1);
        final var hc = currentBar.getHigh().subtract(previousBar.getClose()).absoluteValue();
        final var lc = currentBar.getLow().subtract(previousBar.getClose()).absoluteValue();
        return hl.maximum(hc.maximum(lc));
    }
}
