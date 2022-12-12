package io.walterjr.dao.hibernate;

import io.walterjr.database.HibernateSessionFactory;
import org.hibernate.Session;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

public abstract class HibernateDaoImpl<T, V> implements HibernateDao<T, V> {
    private final Class<T> type;

    protected HibernateDaoImpl(Class<T> type) {
        this.type = type;
    }

    @Override
    public List<T> findAll() {
        final Session session = HibernateSessionFactory.getSessionFactory().openSession();
        session.beginTransaction();

        CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
        CriteriaQuery<T> criteriaQuery = criteriaBuilder.createQuery(type);
        Root<T> root = criteriaQuery.from(type);
        criteriaQuery.select(root);
        List<T> results = session.createQuery(criteriaQuery).getResultList();

        session.getTransaction().commit();
        session.close();
        return results;
    }


}
