package io.walterjr.dao.simple;

import io.walterjr.entity.Employee;
import io.walterjr.mapper.EmployeeMapper;

import java.util.List;

public class EmployeeDao extends SimpleJdbcDaoImpl<Employee, Integer> {

    private static final String SELECT_OPTIMAL = "SELECT " +
            EmployeeMapper.COL_ID + "," +
            EmployeeMapper.COL_FIRST_NAME + "," +
            EmployeeMapper.COL_LAST_NAME + "," +
            EmployeeMapper.COL_UUID + "," +
            EmployeeMapper.COL_EMAIL + "," +
            EmployeeMapper.COL_BIRTHDATE +
            " FROM \"EMPLOYEE\"";

    public static void main(String[] args) {
        EmployeeDao dao = new EmployeeDao();

        for (int i = 0; i < 5; i++) {
            long start = System.currentTimeMillis();

            List<Employee> list = dao.findAll();

            long end = System.currentTimeMillis();
            System.out.printf("Retrieving %d records taken %d ms%n", list.size(), end - start);
        }
    }

    @Override
    public List<Employee> findAll() {
        return getFromQuery(SELECT_OPTIMAL, new EmployeeMapper());
    }

    @Override
    public Employee findById(Integer id) {
        return getFromQuery(SELECT_OPTIMAL, new EmployeeMapper(), id).get(0);
    }
}
