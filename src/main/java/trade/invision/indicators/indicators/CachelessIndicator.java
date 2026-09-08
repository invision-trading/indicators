package trade.invision.indicators.indicators;

import com.google.errorprone.annotations.ImmutableTypeParameter;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.series.Series;

/**
 * {@link CachelessIndicator} is an abstract {@link Indicator} class that permanently disables caching. This is useful
 * for {@link Indicator} implementations that derive their calculated values from existing data without any
 * modifications.
 *
 * @param <T> the {@link Indicator} type
 */
@NullMarked
public abstract class CachelessIndicator<@ImmutableTypeParameter T> extends Indicator<T> {

    /**
     * Calls {@link Indicator#Indicator(Series, int)}.
     */
    public CachelessIndicator(final Series<?> series, final int minimumStableIndex) {
        super(series, minimumStableIndex);
    }

    @SuppressWarnings({"unchecked", "TypeParameterUnusedInFormals"})
    @Override
    public <C extends Indicator<T>> C caching() {
        return (C) this;
    }
}
