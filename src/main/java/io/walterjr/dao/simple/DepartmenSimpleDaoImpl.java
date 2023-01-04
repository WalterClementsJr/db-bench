package io.walterjr.dao.simple;

import io.walterjr.dao.DepartmentDao;
import io.walterjr.entity.Department;
import io.walterjr.mapper.DepartmentMapper;

import java.util.List;

public class DepartmenSimpleDaoImpl extends SimpleJdbcDaoImpl<Department, Integer> implements DepartmentDao {

    public static final String SELECT_OPTIMAL = "SELECT " +
            DepartmentMapper.COL_ID + "," +
            DepartmentMapper.COL_CODE + "," +
            DepartmentMapper.COL_NAME + "," +
            DepartmentMapper.COL_ABBREVIATION + "," +
            DepartmentMapper.COL_URL + "," +
            DepartmentMapper.COL_DESCRIPTION + "," +
            DepartmentMapper.COL_TAGS + "," +
            DepartmentMapper.COL_JURISDICTION_CODE +
            " FROM \"department\"";

    public static void main(String[] args) {
        DepartmenSimpleDaoImpl dao = new DepartmenSimpleDaoImpl();

        for (int i = 0; i < 5; i++) {
            long start = System.currentTimeMillis();

            List<Department> list = dao.findAll();

            long end = System.currentTimeMillis();
            System.out.printf("Retrieving %d records taken %d ms%n", list.size(), end - start);
        }
    }

    @Override
    public List<Department> findAll() {
        return getFromQuery(SELECT_OPTIMAL, new DepartmentMapper());
    }

    @Override
    public Department findById(Integer id) {
        return getFromQuery(SELECT_OPTIMAL, new DepartmentMapper(), id).get(0);
    }
}
