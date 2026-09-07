package trade.invision.indicators.series.bar;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.Series;
import trade.invision.num.Num;
import trade.invision.num.NumFactory;

import java.util.Collection;

/**
 * {@link BarSeries} is a {@link Series} of {@link Bar}s. {@link Bar}s that are added to this {@link BarSeries} that do
 * not have identical {@link Bar#getDuration()}s or are not added chronologically may cause {@link Indicator}s to behave
 * unexpectedly.
 */
@NullMarked
public class BarSeries extends Series<Bar> {

    /**
     * Calls {@link Series#Series(int)}.
     */
    public BarSeries(final int maximumLength) {
        super(maximumLength);
    }

    /**
     * Calls {@link Series#Series(Collection, int)}.
     */
    public BarSeries(final @Nullable Collection<Bar> initialValues, final int maximumLength) {
        super(initialValues, maximumLength);
    }

    /**
     * Calls {@link Series#Series(int, NumFactory)}.
     */
    public BarSeries(final int maximumLength, final @Nullable NumFactory numFactory) {
        super(maximumLength, numFactory);
    }

    /**
     * Calls {@link Series#Series(Collection, int, NumFactory, Num)}.
     */
    public BarSeries(final @Nullable Collection<Bar> initialValues, final int maximumLength,
            final @Nullable NumFactory numFactory, final @Nullable Num epsilon) {
        super(initialValues, maximumLength, numFactory, epsilon);
    }
}
