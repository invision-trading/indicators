package trade.invision.indicators.indicators.meta.series;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.Series;

/**
 * {@link SeriesReference} is an {@link Indicator} to provide values from the given {@link Series}.
 *
 * @param <T> the type
 */
@NullMarked
public class SeriesReference<T> extends CachelessIndicator<T> {

    /**
     * Gets a {@link SeriesReference}.
     *
     * @param series the {@link #getSeries()}
     */
    public static <T> SeriesReference<T> seriesReference(final Series<T> series) {
        return new SeriesReference<>(series);
    }

    protected SeriesReference(final Series<T> series) {
        super(series, 0);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected T calculate(final long index) {
        return (T) series.get(index);
    }
}
