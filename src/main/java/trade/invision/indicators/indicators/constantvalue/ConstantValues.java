package trade.invision.indicators.indicators.constantvalue;

import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.ImmutableTypeParameter;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.Series;

import java.util.List;

/**
 * {@link ConstantValues} is an {@link Indicator} to provide a constant array of values.
 */
@NullMarked
public class ConstantValues<@ImmutableTypeParameter T> extends CachelessIndicator<T> {

    /**
     * Calls {@link #constantValues(Series, List, boolean)} with {@link Series#getListView()}.
     */
    public static <@ImmutableTypeParameter T> ConstantValues<T> constantValues(final Series<T> series,
            final boolean loop) {
        return constantValues(series, series.getListView(), loop);
    }

    /**
     * Calls {@link #constantValues(Series, List, boolean)} with {@link ImmutableList#copyOf(Object[])}
     * <code>values</code>.
     */
    @SafeVarargs
    public static <@ImmutableTypeParameter T> ConstantValues<T> constantValues(final Series<?> series,
            final boolean loop, final T... values) {
        return constantValues(series, ImmutableList.copyOf(values), loop);
    }

    /**
     * Gets a {@link ConstantValues}.
     *
     * @param series the {@link #getSeries()}
     * @param values the constant values {@link List}
     * @param loop   <code>true</code> to loop back to the beginning of <code>values</code> when the end is reached,
     *               otherwise the last value of <code>values</code> will be used when the end is reached
     */
    public static <@ImmutableTypeParameter T> ConstantValues<T> constantValues(final Series<?> series,
            final List<T> values, final boolean loop) {
        return new ConstantValues<>(series, values, loop);
    }

    private final ImmutableList<T> values;
    private final boolean loop;

    protected ConstantValues(final Series<?> series, final List<T> values, final boolean loop) {
        super(series, 0);
        this.values = ImmutableList.copyOf(values);
        this.loop = loop;
    }

    @Override
    protected T calculate(final long index) {
        return loop ? values.get((int) (index % (long) values.size())) :
                index < values.size() ? values.get((int) index) : values.getLast();
    }
}
