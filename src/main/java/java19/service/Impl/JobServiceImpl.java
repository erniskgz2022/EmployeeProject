package java19.service.Impl;
import java19.dao.Impl.JobDaoServiceImpl;
import java19.dao.JobDao;
import java19.models.Job;
import java19.service.JobService;

import java.util.List;

public class JobServiceImpl implements JobService {
    private final JobDao jobDaoSer = new JobDaoServiceImpl();
    @Override
    public void createJobTable() {
    jobDaoSer.createJobTable();
    }

    @Override
    public void addJob(Job job) {
    jobDaoSer.addJob(job);
    }

    @Override
    public Job getJobById(Long jobId) {
        return jobDaoSer.getJobById(jobId);
    }

    @Override
    public List<Job> sortByExperience(String ascOrDesc) {
        return jobDaoSer.sortByExperience(ascOrDesc);
    }

    @Override
    public Job getJobByEmployeeId(Long employeeId) {
        return jobDaoSer.getJobByEmployeeId(employeeId);
    }

    @Override
    public void deleteDescriptionColumn() {
        jobDaoSer.deleteDescriptionColumn();
    }
}
