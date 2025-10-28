package com.springboot.postgres.springboot_postgres.job;

import java.util.List;

public interface JobService {
    List<Job> getAllJobs();
    void createJob(Job job);
}
