package trade.invision.indicators.indicators;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.series.Series;

/**
 * {@link CachingIndicator} is an abstract {@link Indicator} class that permanently enables caching. This is useful for
 * {@link Indicator} implementations that require caching of previously calculated values, such as for recursion.
 *
 * @param <T> the {@link Indicator} type
 */
@NullMarked
public abstract class CachingIndicator<T> extends Indicator<T> {

    /**
     * Calls {@link Indicator#Indicator(Series, int)}.
     */
    public CachingIndicator(final Series<?> series, final int minimumStableIndex) {
        super(series, minimumStableIndex);
        caching();
    }
}
