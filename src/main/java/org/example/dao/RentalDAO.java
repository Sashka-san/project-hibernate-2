package org.example.dao;

import org.example.domain.Rental;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

public class RentalDAO extends GenericDAO<Rental> {
    public RentalDAO(SessionFactory sessionFactory) {
        super(Rental.class, sessionFactory);
    }

    public Rental getObjectRental() {
        Query<Rental> query = getCurrentSession().createQuery("select r from Rental r where r.return_date is null ", Rental.class);
        query.setMaxResults(1);
        return query.getSingleResult();
    }
}
