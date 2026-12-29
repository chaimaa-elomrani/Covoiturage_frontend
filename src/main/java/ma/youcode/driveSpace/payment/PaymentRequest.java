package ma.youcode.driveSpace.payment;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class    PaymentRequest {

    @NotNull(message = "Reservation id is required")
    @Positive(message = "Reservation id must be positive")
    private Long reservationId;


    @NotNull(message = "Payment mode is required")
    private ModePaiement mode;

    private String cardLastFourDigits;
}
