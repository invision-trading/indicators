package trade.invision.indicators.indicators.operation.ternary.operations;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.operation.ternary.TernaryOperation;

import static trade.invision.indicators.indicators.operation.ternary.TernaryOperation.ternaryOperation;

/**
 * {@link BooleanTernaryOperations} provides convenience static methods for creating {@link Boolean}
 * {@link TernaryOperation} {@link Indicator}s.
 */
@NullMarked
public final class BooleanTernaryOperations {

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs an <code>if-else</code> ternary operation on the given
     * operands.
     *
     * @param conditional    the conditional
     * @param trueCondition  the true condition
     * @param falseCondition the false condition
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see TernaryOperation
     */
    public static Indicator<Boolean> ifElse(final Indicator<Boolean> conditional,
            final Indicator<Boolean> trueCondition, final Indicator<Boolean> falseCondition) {
        return ternaryOperation((c, t, f) -> c ? t : f, conditional, trueCondition, falseCondition);
    }
}
