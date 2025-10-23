package java19;

import java19.models.Employee;
import java19.models.Job;
import java19.service.EmployeeService;
import java19.service.Impl.EmployeeServiceImpl;
import java19.service.Impl.JobServiceImpl;
import java19.service.JobService;

public class App 
{
    public static void main( String[] args )
    {
        JobService jobService = new JobServiceImpl();
        EmployeeService employeeService = new EmployeeServiceImpl();

        jobService.createJobTable();
        employeeService.createEmployee();

        jobService.addJob(new Job("Mentor", "Java", "Backend developer", 3));
        jobService.addJob(new Job("Instructor", "JavaScript", "Frontend developer", 2));
        jobService.addJob(new Job("Management", "Java", "Project manager", 5));

        employeeService.addEmployee(new Employee("Ernist", "Asanov", 21, "ernist@gmail.com", 1));
        employeeService.addEmployee(new Employee("Aida", "Bekova", 24, "aida@gmail.com", 2));

        System.out.println("\nAll employees:");
        System.out.println(employeeService.getAllEmployees());

        System.out.println("\nEmployee by email:");
        System.out.println(employeeService.findByEmail("ernist@gmail.com"));

        System.out.println("\nJobs sorted by experience:");
        System.out.println(jobService.sortByExperience("desc"));

        System.out.println("\nEmployee and job by id:");
        System.out.println(employeeService.getEmployeeById(1L));

        System.out.println("\nEmployees by position (Mentor):");
        System.out.println(employeeService.getEmployeeByPosition("Mentor"));
    }
}
