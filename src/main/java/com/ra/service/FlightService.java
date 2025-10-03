package com.ra.service;

import com.ra.model.dto.FlightToCreate;
import com.ra.model.dto.FlightToUpdate;
import com.ra.model.entity.Flight;

import java.util.List;

public interface FlightService {
    List<Flight> getFlights(int offset, int limit, String flightName);
    boolean addFlight(FlightToCreate flightToCreate);
    boolean updateFlight(FlightToUpdate flightToUpdate);
    boolean delete(long id);
    FlightToUpdate findById(long id);
    long countFlights(String flightName);
}
