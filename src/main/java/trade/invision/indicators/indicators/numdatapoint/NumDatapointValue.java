package trade.invision.indicators.indicators.numdatapoint;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.num.NumDatapoint;
import trade.invision.indicators.series.num.NumSeries;
import trade.invision.num.Num;

/**
 * {@link NumDatapointValue} is a {@link Num} {@link Indicator} to provide {@link NumDatapoint#getValue()}.
 */
@NullMarked
public class NumDatapointValue extends CachelessIndicator<Num> {

    /**
     * Gets a {@link NumDatapointValue}.
     *
     * @param numSeries the {@link NumSeries}
     */
    public static NumDatapointValue valueOf(final NumSeries numSeries) {
        return new NumDatapointValue(numSeries);
    }

    private final NumSeries numSeries;

    protected NumDatapointValue(final NumSeries numSeries) {
        super(numSeries, 0);
        this.numSeries = numSeries;
    }

    @Override
    protected Num calculate(final long index) {
        return numSeries.get(index).getValue();
    }
}
