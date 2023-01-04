package io.walterjr.dao;

import io.walterjr.entity.Employee;

import java.util.List;

public interface EmployeeDao extends Dao<Employee, Integer> {
    List<Employee> findAllEmployeesOfDept(Integer deptId);
}
