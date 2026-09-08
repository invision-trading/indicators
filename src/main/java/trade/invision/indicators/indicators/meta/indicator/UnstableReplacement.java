package trade.invision.indicators.indicators.meta.indicator;

import com.google.errorprone.annotations.ImmutableTypeParameter;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;

/**
 * {@link UnstableReplacement} is an {@link Indicator} to provide the values of the given <code>replacement</code>
 * {@link Indicator} instead of the values of the given <code>unstable</code> {@link Indicator} only for all the indices
 * that the <code>unstable</code> {@link Indicator} would provide unstable values for, as determined by
 * {@link Indicator#getMinimumStableIndex()}.
 *
 * @param <T> the type
 */
@NullMarked
public class UnstableReplacement<@ImmutableTypeParameter T> extends Replacement<T> {

    /**
     * Gets a {@link UnstableReplacement}.
     *
     * @param unstable    the unstable {@link Indicator}
     * @param replacement the replacement {@link Indicator}
     */
    public static <@ImmutableTypeParameter T> UnstableReplacement<T> unstableReplacement(final Indicator<T> unstable,
            final Indicator<T> replacement) {
        return new UnstableReplacement<>(unstable, replacement);
    }

    protected UnstableReplacement(final Indicator<T> unstable, final Indicator<T> replacement) {
        super(unstable, replacement, unstable.getMinimumStableIndex());
    }
}
