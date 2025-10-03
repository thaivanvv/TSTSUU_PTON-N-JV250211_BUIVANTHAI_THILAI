package com.ra.repository.imp;

import com.ra.model.entity.Flight;
import com.ra.repository.FlightRepository;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class FlightRepositoryImp implements FlightRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Flight> getFlights(int offset, int limit,String flightName) {
        if(flightName != null && !flightName.isEmpty()){
            return em.createQuery("from Flight where flightName like :name",Flight.class)
                    .setParameter("name","%" + flightName + "%")
                    .setMaxResults(limit)
                    .setFirstResult(offset)
                    .getResultList();
        }
        return em.createQuery("from Flight",Flight.class)
                .setMaxResults(limit)
                .setFirstResult(offset)
                .getResultList();
    }
    
    @Transactional
    @Override
    public boolean addFlight(Flight flight) {
        try{
            em.persist(flight);
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    @Transactional
    @Override
    public boolean updateFlight(Flight flight) {
        try{
            em.merge(flight);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    @Override
    public boolean delete(long id) {
        Flight flight1= findById(id);
        try{
            em.remove(flight1);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Flight findById(long id) {
        return em.find(Flight.class, id);
    }

    @Override
    public long countFlights(String flightName) {
        if(flightName != null && !flightName.isEmpty()){
            return em.createQuery("select count(*) from Flight where flightName like :name ",Long.class)
                    .getSingleResult();
        }
        return em.createQuery("select count(*) from Flight",Long.class)
                .getSingleResult();
    }
}
