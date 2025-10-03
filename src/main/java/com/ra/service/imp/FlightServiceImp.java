package com.ra.service.imp;

import com.ra.model.dto.FlightToCreate;
import com.ra.model.dto.FlightToUpdate;
import com.ra.model.entity.Flight;
import com.ra.repository.FlightRepository;
import com.ra.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class FlightServiceImp implements FlightService {
    @Autowired
    private FlightRepository flightRepository;

    @Override
    public List<Flight> getFlights(int offset, int limit, String flightName) {
        return flightRepository.getFlights(offset, limit, flightName);
    }

    @Override
    public boolean addFlight(FlightToCreate flightDto) {
        if(flightDto != null){
            return flightRepository.addFlight(convertForCreate(flightDto));
        }
        return false;
    }

    @Override
    public boolean updateFlight(FlightToUpdate flightToUpdate) {
        if(flightToUpdate != null){
            return flightRepository.updateFlight(convertForUpdate(flightToUpdate));
        }
        return false;
    }

    @Override
    public boolean delete(long id) {
        Flight flight = flightRepository.findById(id);
        if(flight != null){
            return flightRepository.delete(id);
        }
        return false;
    }

    @Override
    public FlightToUpdate findById(long id) {
        Flight flight = flightRepository.findById(id);
        return FlightToUpdate.builder()
                .flightId(flight.getFlightId())
                .flightName(flight.getFlightName())
                .startingPoint(flight.getStartingPoint())
                .destination(flight.getDestination())
                .departureDate(flight.getDepartureDate())
                .travelTime(flight.getTravelTime())
                .timeUnit(flight.getTimeUnit())
                .travelImage(flight.getTravelImage())
                .status(flight.getStatus())
                .build();
    }

    @Override
    public long countFlights(String flightName) {
        return flightRepository.countFlights(flightName);
    }

    public Flight convertForCreate(FlightToCreate flightDto) {
        return new Flight(
                0,
                flightDto.getFlightName(),
                flightDto.getStartingPoint(),
                flightDto.getDestination(),
                flightDto.getDepartureDate(),
                flightDto.getTravelTime(),
                flightDto.getTimeUnit(),
                flightDto.getTravelImage(),
                1
        );
    }

    public Flight convertForUpdate(FlightToUpdate flightToUpdate){
        return new Flight(
                flightToUpdate.getFlightId(),
                flightToUpdate.getFlightName(),
                flightToUpdate.getStartingPoint(),
                flightToUpdate.getDestination(),
                flightToUpdate.getDepartureDate(),
                flightToUpdate.getTravelTime(),
                flightToUpdate.getTimeUnit(),
                flightToUpdate.getTravelImage(),
                flightToUpdate.getStatus()
        );
    }
}
