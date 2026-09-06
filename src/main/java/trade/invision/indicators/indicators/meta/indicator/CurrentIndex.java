package trade.invision.indicators.indicators.meta.indicator;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.Series;
import trade.invision.num.Num;

/**
 * {@link CurrentIndex} is a {@link Num} {@link Indicator} to provide the current <code>index</code> of the
 * {@link #getValue(long)} call.
 */
@NullMarked
public class CurrentIndex extends CachelessIndicator<Num> {

    /**
     * Gets a {@link CurrentIndex}.
     *
     * @param series the {@link #getSeries()}
     */
    public static CurrentIndex currentIndex(final Series<?> series) {
        return new CurrentIndex(series);
    }

    protected CurrentIndex(final Series<?> series) {
        super(series, 0);
    }

    @Override
    protected Num calculate(final long index) {
        return numOf(index);
    }
}
