package io.walterjr.dao.hibernate;

import io.walterjr.database.HibernateSessionFactory;
import io.walterjr.entity.HibernateEmployee;
import org.hibernate.Session;

import java.util.List;

public class EmployeeHibernateDao extends HibernateDaoImpl<HibernateEmployee, Integer> {

    public static void main(String[] args) {
        EmployeeHibernateDao dao = new EmployeeHibernateDao();

        for (int i = 0; i < 5; i++) {
            long start = System.currentTimeMillis();

            List<HibernateEmployee> list = dao.findAll();

            long end = System.currentTimeMillis();
            System.out.printf("Retrieving %d records taken %d ms%n", list.size(), end - start);
        }
    }

    public EmployeeHibernateDao() {
        super(HibernateEmployee.class);
    }

    @Override
    public boolean save(HibernateEmployee hibernateEmployee) {
        return false;
    }

    @Override
    public boolean saveAll(List<HibernateEmployee> entities) {
        return false;
    }

    @Override
    public boolean update(Integer id, HibernateEmployee hibernateEmployee) {
        return false;
    }

    @Override
    public boolean delete(Integer id) {
        return false;
    }

    @Override
    public List<HibernateEmployee> findAll() {
        final Session session = HibernateSessionFactory.getSessionFactory().openSession();
        session.beginTransaction();

        List<HibernateEmployee> results = session
                .createQuery("SELECT a FROM HibernateEmployee a", HibernateEmployee.class)
                .getResultList();

        session.getTransaction().commit();
        session.close();
        return results;

    }

    @Override
    public HibernateEmployee findById(Integer id) {
        return null;
    }
}
