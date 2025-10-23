package java19.service.Impl;

import java19.dao.EmployeeDaoService;
import java19.dao.Impl.EmployeeDaoServiceImpl;
import java19.models.Employee;
import java19.models.Job;
import java19.service.EmployeeService;

import java.util.List;
import java.util.Map;

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeDaoService empDaoSer =  new EmployeeDaoServiceImpl();
    @Override
    public void createEmployee() {
        empDaoSer.createEmployee();
    }

    @Override
    public void addEmployee(Employee employee) {
        empDaoSer.addEmployee(employee);
    }

    @Override
    public void dropTable() {
        empDaoSer.dropTable();
    }

    @Override
    public void cleanTable() {
        empDaoSer.cleanTable();
    }

    @Override
    public void updateEmployee(Long id, Employee employee) {
        empDaoSer.updateEmployee(id, employee);
    }

    @Override
    public List<Employee> getAllEmployees() {

        return empDaoSer.getAllEmployees();
    }

    @Override
    public Employee findByEmail(String email) {
        return empDaoSer.findByEmail(email);
    }

    @Override
    public Map<Employee, Job> getEmployeeById(Long employeeId) {
        return empDaoSer.getEmployeeById(employeeId);
    }

    @Override
    public List<Employee> getEmployeeByPosition(String position) {
        return empDaoSer.getEmployeeByPosition(position);
    }
}
