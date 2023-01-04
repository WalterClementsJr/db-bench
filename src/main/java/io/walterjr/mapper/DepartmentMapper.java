package io.walterjr.mapper;

import io.walterjr.entity.Department;

import java.sql.ResultSet;
import java.sql.SQLException;

public class DepartmentMapper implements Mapper<Department> {
    public static final String COL_ID = "id";
    public static final String COL_CODE = "code";
    public static final String COL_NAME = "name";
    public static final String COL_ABBREVIATION = "abbreviation";
    public static final String COL_DESCRIPTION = "description";
    public static final String COL_URL = "url";
    public static final String COL_JURISDICTION_CODE = "jurisdiction_code";
    public static final String COL_TAGS = "tags";

    @Override
    public Department mapRow(ResultSet rs) {
        try {
            Department d = new Department();
            d.setId(rs.getInt(COL_ID));
            d.setCode(rs.getString(COL_CODE));
            d.setName(rs.getString(COL_NAME));
            d.setAbbreviation(rs.getString(COL_ABBREVIATION));
            d.setDescription(rs.getString(COL_DESCRIPTION));
            d.setUrl(rs.getString(COL_URL));
            d.setJurisdiction_code(rs.getString(COL_JURISDICTION_CODE));
            d.setTags(rs.getString(COL_TAGS));

            return d;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
