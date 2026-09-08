package trade.invision.indicators.indicators.operation.unary;

import com.google.errorprone.annotations.ImmutableTypeParameter;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;

import java.util.function.Function;

/**
 * {@link UnaryOperation} is an {@link Indicator} that performs a unary operation on one input {@link Indicator}.
 *
 * @param <I> the input type
 * @param <R> the result type
 *
 * @see <a href="https://en.wikipedia.org/wiki/Unary_operation">Wikipedia</a>
 */
@NullMarked
public class UnaryOperation<@ImmutableTypeParameter I, @ImmutableTypeParameter R> extends Indicator<R> {

    /**
     * Gets a {@link UnaryOperation}.
     *
     * @param operator the {@link Function}
     * @param operand  the {@link Indicator} operand
     */
    public static <@ImmutableTypeParameter I, @ImmutableTypeParameter R> UnaryOperation<I, R> unaryOperation(
            final Function<I, R> operator, final Indicator<I> operand) {
        return new UnaryOperation<>(operator, operand);
    }

    private final Function<I, R> operator;
    private final Indicator<I> operand;

    protected UnaryOperation(final Function<I, R> operator, final Indicator<I> operand) {
        super(operand.getSeries(), operand.getMinimumStableIndex());
        this.operator = operator;
        this.operand = operand;
    }

    @Override
    protected R calculate(final long index) {
        return operator.apply(operand.getValue(index));
    }
}
