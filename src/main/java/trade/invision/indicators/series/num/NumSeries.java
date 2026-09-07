package trade.invision.indicators.series.num;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import trade.invision.indicators.series.Series;
import trade.invision.num.Num;
import trade.invision.num.NumFactory;

import java.util.Collection;

/**
 * {@link NumSeries} is a {@link Series} of {@link NumDatapoint}s.
 */
@NullMarked
public class NumSeries extends Series<NumDatapoint> {

    /**
     * Calls {@link Series#Series(int)}.
     */
    public NumSeries(final int maximumLength) {
        super(maximumLength);
    }

    /**
     * Calls {@link Series#Series(Collection, int)}.
     */
    public NumSeries(final @Nullable Collection<NumDatapoint> initialValues, final int maximumLength) {
        super(initialValues, maximumLength);
    }

    /**
     * Calls {@link Series#Series(int, NumFactory)}.
     */
    public NumSeries(final int maximumLength, final @Nullable NumFactory numFactory) {
        super(maximumLength, numFactory);
    }

    /**
     * Calls {@link Series#Series(Collection, int, NumFactory, Num)}.
     */
    public NumSeries(final @Nullable Collection<NumDatapoint> initialValues, final int maximumLength,
            final @Nullable NumFactory numFactory, final @Nullable Num epsilon) {
        super(initialValues, maximumLength, numFactory, epsilon);
    }
}
