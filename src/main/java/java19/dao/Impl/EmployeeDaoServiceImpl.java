package java19.dao.Impl;

import java19.config.DataBaseConfig;
import java19.dao.EmployeeDaoService;
import java19.models.Employee;
import java19.models.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeDaoServiceImpl implements EmployeeDaoService {
    @Override
    public void createEmployee() {

        try {
            Connection connection = DataBaseConfig.getConnection();
            Statement statement = connection.createStatement();
            statement.executeUpdate("""
            create table  employees (
                id serial primary key,
                first_name varchar(50),
                last_name varchar(50),
                age int ,
                email varchar(100),
                job_id int references jobs(id)
            )
            """);
            System.out.println("Employee table created!");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void addEmployee(Employee employee) {
        String sql = "insert into employees(first_name, last_name, age, email, job_id) values(?,?,?,?,?)";
        try {
            Connection connection = DataBaseConfig.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql); {
            ps.setString(1,employee.getFirstName());
            ps.setString(2,employee.getLastName());
            ps.setInt(3,employee.getAge());
            ps.setString(4,employee.getEmail());
            ps.setInt(5,employee.getJobId());
            ps.executeUpdate();
            System.out.println("Employee added!");
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void dropTable() {
        String sql = "drop table if exists employees";
        try {
            Connection connection = DataBaseConfig.getConnection();
            Statement statement = connection.createStatement(); {
                statement.executeUpdate(sql);
                System.out.println("Employee table dropped!");
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void cleanTable() {
        String sql = "truncate table employees";
        try {
            Connection connection = DataBaseConfig.getConnection();
            Statement statement = connection.createStatement();{
                statement.executeUpdate(sql);
                System.out.println("Employee table cleaned!");
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void updateEmployee(Long id, Employee employee) {
            String sql = """
                    update employees set first_name = ?, last_name = ?, age = ?, email = ?, job_id = ? where id = ?;
                    """;
            try {
                Connection connection = DataBaseConfig.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql); {
                    ps.setString(1,employee.getFirstName());
                    ps.setString(2,employee.getLastName());
                    ps.setInt(3,employee.getAge());
                    ps.setString(4,employee.getEmail());
                    ps.setInt(5,employee.getJobId());
                    ps.setLong(6,id);
                    ps.executeUpdate();
                    System.out.println("Employee updated!");
                }
            }catch (SQLException e){
                System.out.println(e.getMessage());
            }
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "select * from employees";
        try {
            Connection connection = DataBaseConfig.getConnection();
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Employee employee = new Employee(
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getInt("job_id")
                );
                employee.setId(rs.getLong("id"));
                employees.add(employee);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return employees ;


    }

    @Override
    public Employee findByEmail(String email) {
        String sql = "select * from employees where email = ?";
        try {
            Connection connection = DataBaseConfig.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Employee e = new Employee(
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getInt("age"),
                rs.getString("email"),
                rs.getInt("job_id")
                );
                e.setId(rs.getLong("id"));
                return e;
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Map<Employee, Job> getEmployeeById(Long employeeId) {
        Map<Employee, Job> map = new HashMap<>();
        String sql = """
                select e.*, j.* from employees e join jobs j on j.id = e.job_id where e.id = ?;
                """;
        try {
            Connection connection = DataBaseConfig.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql); {
                ps.setLong(1,employeeId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    Employee e = new Employee(
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getInt("age"),
                            rs.getString("email"),
                            rs.getInt("job_id")
                    );
                    e.setId(rs.getLong("id"));
                    Job job = new Job(
                            rs.getString("position"),
                            rs.getString("profession"),
                            rs.getString("description"),
                            rs.getInt("experience")
                    );
                    map.put(e, job);
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return Map.of();


    }

    @Override
    public List<Employee> getEmployeeByPosition(String position) {
        List<Employee> employees = new ArrayList<>();
        String sql = "select e.* from employees e join jobs j on j.id = e.job_id where j.position = ?; ";
        try {
            Connection connection = DataBaseConfig.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);{
                ps.setString(1, position);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    Employee e = new Employee(
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getInt("age"),
                            rs.getString("email"),
                            rs.getInt("job_id")
                    );
                    e.setId(rs.getLong("id"));
                    employees.add(e);
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return employees;
    }
}
