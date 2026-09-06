package trade.invision.indicators.series.num;

import com.google.errorprone.annotations.Immutable;
import lombok.Builder;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.num.Num;

import java.time.Instant;

/**
 * {@link NumDatapoint} represents a {@link Num} value at a point in time.
 */
@Value @Builder(toBuilder = true)
@Immutable
@NullMarked
public class NumDatapoint {

    Instant instant;
    Num value;
}
