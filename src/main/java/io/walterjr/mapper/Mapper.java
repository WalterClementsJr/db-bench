package io.walterjr.mapper;

import java.sql.ResultSet;

public interface Mapper<T> {
    T mapRow(ResultSet rs);
}
