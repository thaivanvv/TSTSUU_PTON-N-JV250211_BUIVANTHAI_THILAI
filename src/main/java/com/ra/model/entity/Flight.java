package com.ra.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "flight")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long flightId;
    @Column(name = "filght_name", nullable = false)
    private String flightName;
    @Column(name = "starting_point", nullable = false)
    private String startingPoint;
    @Column(name = "destination", nullable = false)
    private String destination;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "departure_date", nullable = false,columnDefinition = "date")
    private LocalDate departureDate;
    @Column(name = "travel_time", nullable = false,columnDefinition = "int(10)")
    private int travelTime;
    @Column(name = "time_unit", nullable = false)
    private String timeUnit;
    @Column(name = "travel_image", nullable = false)
    private String travelImage;
    @Column(name = "status", columnDefinition = "tinyint")
    private int status;
}
