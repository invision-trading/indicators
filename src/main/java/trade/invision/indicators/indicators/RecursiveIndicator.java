package trade.invision.indicators.indicators;

import com.google.errorprone.annotations.ImmutableTypeParameter;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.series.Series;

import static java.lang.Math.max;
import static java.util.Objects.requireNonNull;

/**
 * {@link RecursiveIndicator} is an abstract {@link CachingIndicator} class for {@link Indicator} subclasses that use
 * recursion in the {@link #calculate(long)} method implementation. If {@link #getValue(long)} is called with an empty
 * {@link Indicator} cache, a {@link StackOverflowError} may occur, so this class replaces recursion with iteration.
 *
 * @param <T> the {@link Indicator} type
 */
@NullMarked
public abstract class RecursiveIndicator<@ImmutableTypeParameter T> extends CachingIndicator<T> {

    /**
     * Calls {@link CachingIndicator#CachingIndicator(Series, int)}.
     */
    public RecursiveIndicator(final Series<?> series, final int minimumStableIndex) {
        super(series, minimumStableIndex);
    }

    @Override
    public T getValue(final long index) {
        for (var seriesIndex = max(series.getStartIndex() - 1, requireNonNull(cacheSeries).getEndIndex() + 1);
                seriesIndex < index; seriesIndex++) {
            super.getValue(seriesIndex);
        }
        return super.getValue(index);
    }
}
