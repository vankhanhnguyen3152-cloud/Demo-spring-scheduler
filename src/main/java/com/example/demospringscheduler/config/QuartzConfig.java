package com.example.demospringscheduler.config;

import com.example.demospringscheduler.job.TimeLogJob;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuartzConfig {

    @Bean
    public JobDetail timeLogJobDetail() {
        return JobBuilder.newJob(TimeLogJob.class)
                .withIdentity("timeLogJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger timeLogJobTrigger(JobDetail timeLogJobDetail) {
        return TriggerBuilder.newTrigger()
                .forJob(timeLogJobDetail)
                .withIdentity("timeLogTrigger")
                .withSchedule(SimpleScheduleBuilder.simpleSchedule()
                        .withIntervalInSeconds(30)
                        .repeatForever())
                .startNow()
                .build();
    }
}
