package io.walterjr.script;

import io.walterjr.dao.simple.DepartmenSimpleDaoImpl;
import io.walterjr.database.DatabaseConnector;
import io.walterjr.entity.Department;
import io.walterjr.entity.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;
import java.util.*;

import static io.walterjr.script.Util.getData;


public class GenerateData {
    private static final int ROWS_COUNT = 3000000;
    public static final ResourceBundle BUNDLE = ResourceBundle.getBundle("benchmark");

    private static List<String> emails;
    private static List<String> fNames;
    private static List<String> lNames;

    private static final Random RANDOM = new Random();

    public static final String SQL_INSERT = "INSERT INTO public.\"EMPLOYEE\"(first_name, last_name, email, uuid, birthdate) VALUES(?,?,?,?,?)";

    public static void main(String[] args) {
        DepartmenSimpleDaoImpl departmentDao = new DepartmenSimpleDaoImpl();
        List<Department> departments = departmentDao.findAll();

        List<Employee> list = generateRandomEmployees(ROWS_COUNT);

        setRandomDepartment(list, departments);

        Util.writeToCsv("employee.csv", list);

//        save(list, true);
    }

    private static void getDataFromFiles() {
        emails = getData("emails.txt");
        fNames = getData("first_names.txt");
        lNames = getData("last_names.txt");
    }

    public static List<Employee> generateRandomEmployees(int size) {
        List<Employee> data = new ArrayList<>(size);
        getDataFromFiles();

        // birthdate limit
        LocalDate start = LocalDate.of(1970, Month.JANUARY, 1);
        long days = ChronoUnit.DAYS.between(start, LocalDate.now());

        for (int i = 0; i < size; i++) {
            Employee emp = new Employee();

            emp.setFirstName(fNames.get(RANDOM.nextInt(fNames.size())));
            emp.setLastName(lNames.get(RANDOM.nextInt(lNames.size())));

            emp.setEmail(
                    String.format("%s.%s@%s",
                            emp.getLastName().toLowerCase(),
                            emp.getFirstName().toLowerCase().charAt(0),
                            emails.get(RANDOM.nextInt(emails.size()))
                    ));
            emp.setUuid(UUID.randomUUID());
            emp.setBirthDate(start.plusDays(RANDOM.nextInt((int) days + 1)));

            data.add(emp);
        }
        return data;
    }

    public static void setRandomDepartment(List<Employee> employees, List<Department> departments) {
        for (Employee e : employees) {
            e.setDeptId(departments.get(RANDOM.nextInt(departments.size())).getId());
        }
    }

    public static boolean save(List<Employee> employees, boolean saveBatch) {
        try (Connection connection = DatabaseConnector.getConnection()) {
            long start = System.currentTimeMillis();

            if (saveBatch) {
                saveBatch(employees, connection);
            } else {
                saveOne(employees, connection);
            }
            long end = System.currentTimeMillis();
            System.out.println(employees.size() + " records taken = " + (end - start) + "ms");

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void saveBatch(List<Employee> employees, Connection connection) throws SQLException {
        connection.setAutoCommit(false);
        int batchSize = ROWS_COUNT / 10;

        try (PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
            for (int i = 0; i < employees.size(); i++) {
                Employee e = employees.get(i);
                setParameter(statement, e.getFirstName(), e.getLastName(), e.getEmail(), e.getUuid(), e.getBirthDate());
                statement.addBatch();

                if (i % batchSize == 0 || i == employees.size() - 1) {
                    statement.executeBatch();
                    connection.commit();
                    System.out.println("Batch committed");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void saveOne(List<Employee> employees, Connection connection) throws SQLException {
        connection.setAutoCommit(false);

        try (PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
            for (Employee e : employees) {
                setParameter(statement, e.getFirstName(), e.getLastName(), e.getEmail(), e.getUuid(), e.getBirthDate());

                statement.executeUpdate();
            }
            connection.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    static void setParameter(PreparedStatement statement, Object... parameters) {
        try {
            for (int i = 0; i < parameters.length; i++) {
                statement.setObject(i + 1, parameters[i]);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


