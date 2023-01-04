package io.walterjr.mapper;

import io.walterjr.entity.Employee;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class EmployeeMapper implements Mapper<Employee> {
    public static final String COL_ID = "id";
    public static final String COL_FIRST_NAME = "first_name";
    public static final String COL_LAST_NAME = "last_name";
    public static final String COL_UUID = "uuid";
    public static final String COL_BIRTHDATE = "birthdate";
    public static final String COL_EMAIL = "email";
    public static final String COL_DEPT_ID = "dept_id";

    @Override
    public Employee mapRow(ResultSet rs) {
        try {
            Employee e = new Employee();
            e.setId(rs.getInt(COL_ID));
            e.setFirstName(rs.getString(COL_FIRST_NAME));
            e.setLastName(rs.getString(COL_LAST_NAME));
            e.setUuid(UUID.fromString(rs.getString(COL_UUID)));
            e.setBirthDate(rs.getDate(COL_BIRTHDATE).toLocalDate());
            e.setEmail(rs.getString(COL_EMAIL));
            e.setDeptId(rs.getInt(COL_DEPT_ID));

            return e;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
