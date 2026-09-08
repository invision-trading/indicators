package trade.invision.indicators.indicators.operation.unary.operations;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.operation.unary.UnaryOperation;

import static trade.invision.indicators.indicators.operation.unary.UnaryOperation.unaryOperation;

/**
 * {@link BooleanUnaryOperations} provides convenience static methods for creating {@link Boolean}
 * {@link UnaryOperation} {@link Indicator}s.
 */
@NullMarked
public final class BooleanUnaryOperations {

    /**
     * Creates a {@link Boolean} {@link Indicator} that invokes the logical <i>NOT</i> (inverse) unary operation on the
     * given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Boolean> not(final Indicator<Boolean> operand) {
        return unaryOperation(o -> !o, operand);
    }
}
