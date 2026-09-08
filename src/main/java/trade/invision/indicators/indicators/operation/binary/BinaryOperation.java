package trade.invision.indicators.indicators.operation.binary;

import com.google.errorprone.annotations.ImmutableTypeParameter;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;

import java.util.function.BiFunction;

import static java.lang.Math.max;

/**
 * {@link BinaryOperation} is an {@link Indicator} that performs a binary operation on two input {@link Indicator}s.
 *
 * @param <A> the first input type
 * @param <B> the second input type
 * @param <R> the result type
 *
 * @see <a href="https://en.wikipedia.org/wiki/Binary_operation">Wikipedia</a>
 */
@NullMarked
public class BinaryOperation<@ImmutableTypeParameter A, @ImmutableTypeParameter B, @ImmutableTypeParameter R>
        extends Indicator<R> {

    /**
     * Gets a {@link BinaryOperation}.
     *
     * @param operator      the {@link BiFunction}
     * @param firstOperand  the first {@link Indicator} operand
     * @param secondOperand the second {@link Indicator} operand
     */
    public static <@ImmutableTypeParameter A, @ImmutableTypeParameter B, @ImmutableTypeParameter R>
    BinaryOperation<A, B, R> binaryOperation(final BiFunction<A, B, R> operator, final Indicator<A> firstOperand,
            final Indicator<B> secondOperand) {
        return new BinaryOperation<>(operator, firstOperand, secondOperand);
    }

    private final BiFunction<A, B, R> operator;
    private final Indicator<A> firstOperand;
    private final Indicator<B> secondOperand;

    protected BinaryOperation(final BiFunction<A, B, R> operator, final Indicator<A> firstOperand,
            final Indicator<B> secondOperand) {
        super(firstOperand.getSeries(),
                max(firstOperand.getMinimumStableIndex(), secondOperand.getMinimumStableIndex()));
        this.operator = operator;
        this.firstOperand = firstOperand;
        this.secondOperand = secondOperand;
    }

    @Override
    protected R calculate(final long index) {
        return operator.apply(firstOperand.getValue(index), secondOperand.getValue(index));
    }
}
