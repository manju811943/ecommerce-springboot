package com.ecommerce_project.ecommerce.CronJobs;
import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Autowired;
import com.ecommerce_project.ecommerce.CronJobs.EmailSender;

public class OfferJob implements Job {
    @Autowired
    private EmailSender emailService;

    @Override
    public void execute(JobExecutionContext context) {
        JobDataMap dataMap = context.getMergedJobDataMap();
        String to = dataMap.getString("email");
        String subject = dataMap.getString("subject");
        String body = dataMap.getString("body");

        emailService.sendOfferEmail(to, subject, body);
    }
}