package trade.invision.indicators.indicators.ma;

import trade.invision.indicators.indicators.ma.ema.DoubleExponentialMovingAverage;
import trade.invision.indicators.indicators.ma.ema.ExponentialMovingAverage;
import trade.invision.indicators.indicators.ma.ema.TripleExponentialMovingAverage;
import trade.invision.indicators.indicators.ma.ema.WellesWilderMovingAverage;
import trade.invision.indicators.indicators.ma.ema.ZeroLagExponentialMovingAverage;
import trade.invision.indicators.indicators.ma.hma.HullMovingAverage;
import trade.invision.indicators.indicators.ma.kama.KaufmansAdaptiveMovingAverage;
import trade.invision.indicators.indicators.ma.lsma.LeastSquaresMovingAverage;
import trade.invision.indicators.indicators.ma.lsma.PredictiveLeastSquaresMovingAverage;
import trade.invision.indicators.indicators.ma.sma.SimpleMovingAverage;
import trade.invision.indicators.indicators.ma.wma.LinearlyWeightedMovingAverage;
import trade.invision.indicators.indicators.ma.wma.WeightedMovingAverage;

/**
 * {@link MovingAverageType} defines moving average type enums for {@link MovingAverageSupplier}.
 */
public enum MovingAverageType {

    /**
     * {@link SimpleMovingAverage}
     */
    SIMPLE,

    /**
     * {@link ExponentialMovingAverage}
     */
    EXPONENTIAL,

    /**
     * {@link DoubleExponentialMovingAverage}
     */
    DOUBLE_EXPONENTIAL,

    /**
     * {@link TripleExponentialMovingAverage}
     */
    TRIPLE_EXPONENTIAL,

    /**
     * {@link WellesWilderMovingAverage}
     */
    WELLES_WILDER,

    /**
     * {@link ZeroLagExponentialMovingAverage}
     */
    ZERO_LAG_EXPONENTIAL,

    /**
     * {@link HullMovingAverage}
     */
    HULL,

    /**
     * {@link KaufmansAdaptiveMovingAverage}
     */
    KAUFMANS_ADAPTIVE,

    /**
     * {@link LeastSquaresMovingAverage}
     */
    LEAST_SQUARES,

    /**
     * {@link PredictiveLeastSquaresMovingAverage}
     */
    PREDICTIVE_LEAST_SQUARES,

    /**
     * {@link WeightedMovingAverage}
     */
    WEIGHTED,

    /**
     * {@link LinearlyWeightedMovingAverage}
     */
    LINEARLY_WEIGHTED
}
