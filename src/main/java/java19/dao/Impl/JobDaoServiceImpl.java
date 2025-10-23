package java19.dao.Impl;
import java19.config.DataBaseConfig;
import java19.dao.JobDao;
import java19.models.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDaoServiceImpl implements JobDao {
    @Override
    public void createJobTable() {
        String sql = """
            create table jobs(
                id serial primary key,
                position varchar,
                profession varchar,
                description varchar,
                experience int )
            """;
        try (Connection connection = DataBaseConfig.getConnection();
             Statement statement = connection.createStatement()) {
             statement.executeUpdate(sql);
            System.out.println("Job table created!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void addJob(Job job) {
            String sql = "insert into jobs(position, profession, description, experience) values(?,?,?,?)";
            try {
                Connection connection = DataBaseConfig.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);{
                    ps.setString(1,job.getPosition());
                    ps.setString(2,job.getProfession());
                    ps.setString(3,job.getDescription());
                    ps.setInt(4,job.getExperience());
                    ps.executeUpdate();
                    System.out.println("Job added!");
                }
            }catch (SQLException e){
                System.out.println(e.getMessage());
            }
    }

    @Override
    public Job getJobById(Long jobId) {
        String sql = "select * from jobs where id = ?";
        try {
            Connection connection = DataBaseConfig.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);{
                ps.setLong(1,jobId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    return new Job(
                            rs.getString("position"),
                            rs.getString("profession"),
                            rs.getString("description"),
                            rs.getInt("experience")
                    );
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Job> sortByExperience(String ascOrDesc) {
        List<Job> jobs = new ArrayList<>();
        String order = "ASC";
        if ("DESC".equalsIgnoreCase(ascOrDesc)) {
            order = "DESC";
        }
        String sql = "select * from jobs order by experience " + order;
        try {
            Connection connection = DataBaseConfig.getConnection();
            Statement st = connection.createStatement();{
                ResultSet rs = st.executeQuery(sql);
                while (rs.next()) {
                    jobs.add(new Job(
                            rs.getString("position"),
                            rs.getString("profession"),
                            rs.getString("description"),
                            rs.getInt("experience")
                    ));
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return jobs;
    }

    @Override
    public Job getJobByEmployeeId(Long employeeId) {
        String sql = "select * from jobs j join employees e on j.id = e.job_id  where e.id = ?";
        try {
            Connection connection = DataBaseConfig.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setLong(1,employeeId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Job(
                        rs.getString("position"),
                        rs.getString("profession"),
                        rs.getString("description"),
                        rs.getInt("experience")
                );
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void deleteDescriptionColumn() {
        String sql = "alter table jobs drop column description;";
        try {
            Connection connection = DataBaseConfig.getConnection();
            Statement st = connection.createStatement();
            st.executeUpdate(sql);
            System.out.println("Jobs dropped!");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
