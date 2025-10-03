package com.ra.model.dto;

import lombok.*;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class FlightToUpdate {
    private long flightId;
    @NotBlank(message = "khong duoc de trong!")
    private String flightName;
    @NotBlank(message = "khong duoc de trong!")
    private String startingPoint;
    @NotBlank(message = "khong duoc de trong!")
    private String destination;
    @NotNull(message = "khong duoc de trong!")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate departureDate;
    @Min(value = 0, message = "phai lon hon 0")
    private int travelTime;
    @NotBlank(message = "khong duoc de trong!")
    private String timeUnit;
    @NotBlank(message = "khong duoc de trong!")
    private String travelImage;
    @NotNull(message = "khong duoc de trong!")
    private int status;
}
