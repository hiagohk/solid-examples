package DIP;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record Payment(
        UUID id,
        PaymentType type,
        BigDecimal value,
        LocalDateTime date
) {}