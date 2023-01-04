package io.walterjr.dao.simple;

import io.walterjr.entity.Employee;
import io.walterjr.mapper.EmployeeMapper;

import java.util.List;

public class EmployeeDaoSimpleImpl extends SimpleJdbcDaoImpl<Employee, Integer> implements io.walterjr.dao.EmployeeDao {

    public static final String SELECT_OPTIMAL = "SELECT " +
            EmployeeMapper.COL_ID + "," +
            EmployeeMapper.COL_FIRST_NAME + "," +
            EmployeeMapper.COL_LAST_NAME + "," +
            EmployeeMapper.COL_UUID + "," +
            EmployeeMapper.COL_EMAIL + "," +
            EmployeeMapper.COL_DEPT_ID + "," +
            EmployeeMapper.COL_BIRTHDATE +
            " FROM \"employee\"";

    public static void main(String[] args) {
        EmployeeDaoSimpleImpl dao = new EmployeeDaoSimpleImpl();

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
        return getFromQuery(
                String.format("%s WHERE %s = ?", SELECT_OPTIMAL, EmployeeMapper.COL_ID),
                new EmployeeMapper(),
                id).get(0);
    }

    @Override
    public List<Employee> findAllEmployeesOfDept(Integer deptId) {
        return getFromQuery(
                String.format("%s WHERE %s = ?", EmployeeDaoSimpleImpl.SELECT_OPTIMAL, EmployeeMapper.COL_DEPT_ID),
                new EmployeeMapper(),
                deptId);
    }
}
