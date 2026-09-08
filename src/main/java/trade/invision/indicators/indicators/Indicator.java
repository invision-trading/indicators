package trade.invision.indicators.indicators;

import com.google.errorprone.annotations.Immutable;
import com.google.errorprone.annotations.ImmutableTypeParameter;
import lombok.Getter;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import trade.invision.indicators.series.Series;
import trade.invision.num.Num;
import trade.invision.num.NumFactory;

/**
 * {@link Indicator} is an abstract class for performing calculations on a {@link Series} or another {@link Indicator},
 * with optional result caching (disabled by default). An {@link Indicator} will implement some formula/algorithm and
 * provide the result of the calculation at a given <code>index</code>. Calculated values should be of an
 * {@link Immutable} type. This class is not thread-safe.
 *
 * @param <T> the {@link ImmutableTypeParameter}
 *
 * @see <a href="https://www.investopedia.com/terms/i/indicator.asp">Investopedia</a>
 */
@NullMarked
public abstract class Indicator<@ImmutableTypeParameter T> {

    /**
     * The {@link Series} this {@link Indicator} may use in calculations.
     */
    protected final @Getter Series<?> series;
    /**
     * The minimum <code>index</code> (inclusive) that this {@link Indicator} will start to perform calculations
     * correctly at.
     */
    protected final @Getter int minimumStableIndex;
    protected @Nullable CacheSeries cacheSeries;
    protected long cachedIndex;
    protected @Nullable T cachedValue;
    protected long cachedAddCallCount;

    /**
     * Instantiates a new {@link Indicator}.
     *
     * @param series             the {@link #getSeries()}
     * @param minimumStableIndex the {@link #getMinimumStableIndex()}
     */
    public Indicator(final Series<?> series, final int minimumStableIndex) {
        this.series = series;
        this.minimumStableIndex = minimumStableIndex;
        cachedIndex = -1;
        cachedAddCallCount = -1;
    }

    /**
     * Performs the calculation of this {@link Indicator} at the given <code>index</code>.
     *
     * @param index the index
     *
     * @return the result (never <code>null</code>)
     */
    protected abstract T calculate(long index);

    /**
     * Computes the value of this {@link Indicator} at the given <code>index</code>. Regardless of {@link #isCaching()},
     * if {@link #getSeries()} has not been modified since the previous method call was invoked with the same
     * <code>index</code> as the current method call, then this {@link Indicator} does not recalculate the value for
     * <code>index</code> and a cached value is returned. If {@link #isCaching()} is <code>true</code>, then the cached
     * value for <code>index</code> is returned if it has been previously calculated, except if <code>index</code> is
     * equal to {@link #getSeries()} {@link Series#getEndIndex()} and {@link #getSeries()} has changed, then the value
     * is recalculated and the cache is updated. If <code>index</code> is greater than {@link #getSeries()}
     * {@link Series#getEndIndex()}, then the calculation is attempted, but may throw an
     * {@link IndexOutOfBoundsException}. If <code>index</code> is less than {@link #getSeries()}
     * {@link Series#getStartIndex()}, then <code>0</code> is used to avoid calculating on a value that has already been
     * removed from {@link #getSeries()} and to use this {@link Indicator}'s default first value so that a
     * {@link StackOverflowError} is avoided in recursive calculations.
     *
     * @param index the index
     *
     * @return the result (never <code>null</code>)
     *
     * @see #caching()
     */
    public T getValue(final long index) {
        if (index > series.getEndIndex()) {
            return calculate(index);
        }
        if (index < series.getStartIndex()) {
            return calculate(0);
        }
        if (index == cachedIndex && cachedValue != null && series.getAddCallCount() == cachedAddCallCount) {
            return cachedValue;
        }
        T value;
        if (cacheSeries != null) {
            // Ensure the `cacheSeries` indices follow the `series` indices
            for (var count = cacheSeries.getEndIndex(); count < series.getEndIndex(); count++) {
                cacheSeries.add(null);
            }
            if (index == series.getEndIndex() && series.getAddCallCount() != cachedAddCallCount) {
                value = calculate(index);
                cacheSeries.replaceLast(value);
            } else {
                value = cacheSeries.get(index);
                if (value == null) {
                    value = calculate(index);
                    cacheSeries.set(index, value);
                }
            }
        } else {
            value = calculate(index);
        }
        cachedIndex = index;
        cachedValue = value;
        cachedAddCallCount = series.getAddCallCount();
        return value;
    }

    protected final class CacheSeries extends Series<@Nullable T> {

        private CacheSeries() {
            super(series.getMaximumLength());
        }

        private void set(final long index, final T value) {
            values.set((int) (index - startIndex), value);
        }
    }

    /**
     * Permanently enables caching of this {@link Indicator}'s calculated values in order to optimize
     * {@link #getValue(long)} for non-ending indices. The cache should be enabled when consumers of this
     * {@link Indicator} use the calculated values of non-ending indices, as opposed to only using the calculated value
     * of the end index (e.g. {@link Series#getEndIndex()}). The cache size is equal to {@link #getSeries()}
     * {@link Series#getMaximumLength()}.
     *
     * @return this {@link Indicator}, for method chaining
     */
    @SuppressWarnings({"unchecked", "TypeParameterUnusedInFormals"})
    public <C extends Indicator<T>> C caching() {
        if (cacheSeries == null) {
            cacheSeries = new CacheSeries();
        }
        return (C) this;
    }

    /**
     * If {@link #isCaching()} is <code>true</code>, purges the cache by resetting {@link #cacheSeries}.
     *
     * @see #caching()
     */
    protected void purgeCache() {
        if (cacheSeries != null) {
            cacheSeries = new CacheSeries();
        }
    }

    /**
     * @return <code>true</code> if this {@link Indicator} has caching enabled, <code>false</code> otherwise
     *
     * @see #caching()
     */
    public boolean isCaching() {
        return cacheSeries != null;
    }

    /**
     * @return convenience method for {@link #getSeries()} {@link Series#getNumFactory()} {@link NumFactory#of(Num)}
     */
    protected Num numOf(final Number number) {
        return series.getNumFactory().of(number);
    }

    /**
     * @return convenience method for {@link #getSeries()} {@link Series#getNumFactory()} {@link NumFactory#of(String)}
     */
    protected Num numOf(final String string) {
        return series.getNumFactory().of(string);
    }
}
