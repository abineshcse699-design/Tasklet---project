package com.example.Tasklet.config;
import com.example.Tasklet.kafkatasklet.KafkaTasklet;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    @Bean
    public Step kafkaStep(JobRepository jobRepository,
                          PlatformTransactionManager transactionManager,
                          KafkaTasklet kafkaTasklet) {

        return new StepBuilder("kafkaStep", jobRepository)
                .tasklet(kafkaTasklet, transactionManager)
                .build();
    }

    @Bean
    public Job kafkaJob(JobRepository jobRepository,
                        Step kafkaStep) {

        return new JobBuilder("kafkaJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(kafkaStep)
                .build();
    }
}
