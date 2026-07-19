package com.ecommerce_project.ecommerce.Controller;

import org.quartz.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce_project.ecommerce.CronJobs.EmailSender;
import com.ecommerce_project.ecommerce.CronJobs.OfferJob;
import com.ecommerce_project.ecommerce.Entity.Customer;
import com.ecommerce_project.ecommerce.Repository.CustomerRepository;

@RestController
public class CustomerController {
    @Autowired
    private CustomerRepository customerRepository;


    @Autowired
    private Scheduler quartzScheduler;
    @PostMapping("/customer")
    public Customer saveCustomer(@RequestBody Customer customer){
        return this.customerRepository.save(customer);
    }


    @GetMapping("/send-mail")  //😀
    public String scheduleEmailJob() throws SchedulerException {
        JobDetail jobDetail = JobBuilder.newJob(OfferJob.class)
                .withIdentity("send-offer-job")
                .usingJobData("email", "connect.teju7676@gmail.com")
                .usingJobData("subject", "Special Deals Just for You!")
                .usingJobData("body", "Hi there! Check out our latest offers on electronics...")
                .build();

        Trigger trigger = TriggerBuilder.newTrigger()
                .startNow() // 👈 this executes immediately, or you can schedule it with a time
                .build();

        quartzScheduler.scheduleJob(jobDetail, trigger);
        System.out.println("fixed!");
        return "Email job scheduled!";
    }



}
