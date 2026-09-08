package trade.invision.indicators.indicators.meta.indicator;

import com.google.errorprone.annotations.ImmutableTypeParameter;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;

/**
 * {@link Replacement} is an {@link Indicator} to provide the values of the given <code>replacement</code>
 * {@link Indicator} instead of the values of the given <code>replacee</code> {@link Indicator} only for all the indices
 * that are less than the given <code>replacementIndex</code>.
 *
 * @param <T> the type
 */
@NullMarked
public class Replacement<@ImmutableTypeParameter T> extends CachelessIndicator<T> {

    /**
     * Gets a {@link Replacement}.
     *
     * @param replacee         the replacee {@link Indicator}
     * @param replacement      the replacement {@link Indicator}
     * @param replacementIndex the replacement index
     */
    public static <@ImmutableTypeParameter T> Replacement<T> replacement(final Indicator<T> replacee,
            final Indicator<T> replacement, final int replacementIndex) {
        return new Replacement<>(replacee, replacement, replacementIndex);
    }

    private final Indicator<T> replacee;
    private final Indicator<T> replacement;
    private final int replacementIndex;

    protected Replacement(final Indicator<T> replacee, final Indicator<T> replacement, final int replacementIndex) {
        super(replacee.getSeries(), replacement.getMinimumStableIndex());
        this.replacee = replacee;
        this.replacement = replacement;
        this.replacementIndex = replacementIndex;
    }

    @Override
    protected T calculate(final long index) {
        return index < replacementIndex ? replacement.getValue(index) : replacee.getValue(index);
    }
}
