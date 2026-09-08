package trade.invision.indicators.indicators.movingaverage;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.movingaverage.exponential.DoubleExponentialMovingAverage;
import trade.invision.indicators.indicators.movingaverage.exponential.ExponentialMovingAverage;
import trade.invision.indicators.indicators.movingaverage.exponential.TripleExponentialMovingAverage;
import trade.invision.indicators.indicators.movingaverage.exponential.WellesWilderMovingAverage;
import trade.invision.indicators.indicators.movingaverage.exponential.ZeroLagExponentialMovingAverage;
import trade.invision.indicators.indicators.movingaverage.hull.HullMovingAverage;
import trade.invision.indicators.indicators.movingaverage.kaufmansadaptive.KaufmansAdaptiveMovingAverage;
import trade.invision.indicators.indicators.movingaverage.leastsquares.LeastSquaresMovingAverage;
import trade.invision.indicators.indicators.movingaverage.leastsquares.PredictiveLeastSquaresMovingAverage;
import trade.invision.indicators.indicators.movingaverage.simple.SimpleMovingAverage;
import trade.invision.indicators.indicators.movingaverage.weighted.LinearlyWeightedMovingAverage;
import trade.invision.indicators.indicators.movingaverage.weighted.WeightedMovingAverage;

/**
 * {@link MovingAverageType} defines moving average type enums for {@link MovingAverageSupplier}.
 */
@NullMarked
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
