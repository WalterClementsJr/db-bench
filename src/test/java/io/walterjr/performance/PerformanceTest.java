package io.walterjr.performance;

import io.walterjr.dao.simple.EmployeeDaoSimpleImpl;
import io.walterjr.entity.Employee;
import org.junit.jupiter.api.Test;

import java.util.List;

public class PerformanceTest {

    @Test
    public void handMappingPerformance() {
        long start = System.currentTimeMillis();


        EmployeeDaoSimpleImpl dao = new EmployeeDaoSimpleImpl();
        List<Employee> list = dao.findAll();

        long end = System.currentTimeMillis();
        System.out.printf("Retrieving %d records taken %d ms\n", list.size(), end - start);
    }
}
