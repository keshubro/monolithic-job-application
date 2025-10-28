package com.springboot.postgres.springboot_postgres.job.impl;

import com.springboot.postgres.springboot_postgres.job.Job;
import com.springboot.postgres.springboot_postgres.job.JobRepository;
import com.springboot.postgres.springboot_postgres.job.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public void createJob(Job job) {
        jobRepository.save(job);
    }
}
