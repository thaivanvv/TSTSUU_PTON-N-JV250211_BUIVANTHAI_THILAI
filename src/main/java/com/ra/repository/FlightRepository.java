package com.ra.repository;


import com.ra.model.entity.Flight;

import java.util.List;

public interface FlightRepository {
    List<Flight> getFlights(int offset, int limit,String flightName);
    boolean addFlight(Flight flight);
    boolean updateFlight(Flight flight);
    boolean delete(long id);
    Flight findById(long id);
    long countFlights(String flightName);
}
