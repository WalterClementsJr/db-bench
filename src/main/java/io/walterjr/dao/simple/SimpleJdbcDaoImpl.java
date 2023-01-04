package io.walterjr.dao.simple;

import io.walterjr.database.DatabaseConnector;
import io.walterjr.mapper.Mapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public abstract class SimpleJdbcDaoImpl<T, V> implements SimpleJdbcDao<T, V> {
    @Override
    public boolean save(T t) {
        return false;
    }

    @Override
    public boolean saveAll(List<T> entities) {
        return false;
    }

    @Override
    public boolean update(V id, T t) {
        return false;
    }

    @Override
    public boolean delete(V id) {
        return false;
    }

    protected <T> List<T> getFromQuery(String sql, Mapper<T> rowMapper, Object... parameters) {
        List<T> results = new ArrayList<>();

        try (Connection connection = DatabaseConnector.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(sql);
            setParameter(statement, parameters);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                results.add(rowMapper.mapRow(resultSet));
            }
            return results;
        } catch (SQLException e) {
            return results;
        }
    }

    private void setParameter(PreparedStatement statement, Object... parameters) {
        try {
            for (int i = 0; i < parameters.length; i++) {
                statement.setObject(i + 1, parameters[i]);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
