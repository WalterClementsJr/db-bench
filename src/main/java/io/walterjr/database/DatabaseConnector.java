package io.walterjr.database;


import io.walterjr.script.GenerateData;
import org.postgresql.ds.PGSimpleDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnector {
    private DatabaseConnector() {

    }

    private static PGSimpleDataSource dataSource = null;

    public static Connection getConnection() throws SQLException {
        if (dataSource != null) {
            return dataSource.getConnection();
        }
        int[] ports = new int[]{Integer.parseInt(GenerateData.BUNDLE.getString("port"))};

        dataSource = new PGSimpleDataSource();
        dataSource.setServerNames(new String[]{GenerateData.BUNDLE.getString("host")});
        dataSource.setPortNumbers(ports);
        dataSource.setDatabaseName(GenerateData.BUNDLE.getString("database"));
        dataSource.setUser(GenerateData.BUNDLE.getString("username"));
        dataSource.setPassword(GenerateData.BUNDLE.getString("password"));
        dataSource.setSsl(false);

        return dataSource.getConnection();
    }
}
