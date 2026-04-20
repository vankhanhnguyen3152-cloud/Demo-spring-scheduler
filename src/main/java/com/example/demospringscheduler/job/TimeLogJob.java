package com.example.demospringscheduler.job;

import java.time.Instant;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.DisallowConcurrentExecution;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@DisallowConcurrentExecution
public class TimeLogJob implements Job {

    private static final Logger log = LoggerFactory.getLogger(TimeLogJob.class);

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        log.info("[DEMO-QUARTZ] Current time: {}", Instant.now());
    }
}
