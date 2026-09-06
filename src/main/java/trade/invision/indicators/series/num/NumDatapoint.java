package trade.invision.indicators.series.num;

import com.google.errorprone.annotations.Immutable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;
import trade.invision.num.Num;

import java.time.Instant;

/**
 * {@link NumDatapoint} represents a {@link Num} value at a point in time.
 */
@Value @AllArgsConstructor @Builder(toBuilder = true)
@Immutable
public class NumDatapoint {

    Instant instant;
    Num value;
}
