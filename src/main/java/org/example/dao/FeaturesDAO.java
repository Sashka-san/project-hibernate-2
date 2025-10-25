package org.example.dao;

import org.example.domain.Features;
import org.hibernate.SessionFactory;

public class FeaturesDAO extends GenericDAO<Features> {
    public FeaturesDAO(SessionFactory sessionFactory) {
        super(Features.class, sessionFactory);
    }
}
