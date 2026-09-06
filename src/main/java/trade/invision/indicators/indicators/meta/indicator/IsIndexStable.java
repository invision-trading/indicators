package trade.invision.indicators.indicators.meta.indicator;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;

/**
 * {@link IsIndexStable} is a {@link Boolean} {@link Indicator} to check if a given <code>index</code> is greater than
 * or equal to the given {@link Indicator}'s {@link #getMinimumStableIndex()}.
 */
@NullMarked
public class IsIndexStable extends CachelessIndicator<Boolean> {

    /**
     * Gets a {@link IsIndexStable}.
     *
     * @param indicator the {@link Indicator}
     */
    public static IsIndexStable isIndexStable(final Indicator<?> indicator) {
        return new IsIndexStable(indicator);
    }

    private final int stableIndex;

    protected IsIndexStable(final Indicator<?> indicator) {
        super(indicator.getSeries(), 0);
        stableIndex = indicator.getMinimumStableIndex();
    }

    @Override
    protected Boolean calculate(final long index) {
        return index >= stableIndex;
    }
}
