package trade.invision.indicators.indicators.moneyflow.directional;

import com.google.errorprone.annotations.Immutable;
import lombok.Builder;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.num.Num;

/**
 * {@link DirectionalMoneyFlowResult} contains the results for {@link DirectionalMoneyFlow}.
 */
@Value @Builder(toBuilder = true)
@Immutable
@NullMarked
public class DirectionalMoneyFlowResult {

    /**
     * The negative money flow.
     */
    Num negative;
    /**
     * The positive money flow.
     */
    Num positive;
}
