package ISP;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record Payment(
        UUID id,
        String type,
        BigDecimal value,
        LocalDateTime date
) {}