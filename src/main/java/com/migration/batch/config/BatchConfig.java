package com.migration.batch.config;

import com.migration.batch.model.User;
import org.springframework.batch.core.*;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.support.ListItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.Arrays;
import java.util.List;


@Configuration
public class BatchConfig {

    @Bean
    public ItemReader<User> reader() {
        List<User> legacyUsers = Arrays.asList(
            new User("john.doe", "john@legacy.com", "ACTIVE"),
            new User("jane.smith", "jane@legacy.com", "INACTIVE")
        );
        return new ListItemReader<>(legacyUsers);
    }

    @Bean
    public ItemProcessor<User, User> processor() {
        return user -> new User(user.username(), user.email().toLowerCase(), "MIGRATED");
    }

    @Bean
    public ItemWriter<User> writer() {
        return chunk -> chunk.forEach(user -> System.out.println("Migrating user: " + user.username()));
    }

    @Bean
    public Job migrationJob(JobRepository jobRepository, Step step1) {
        return new JobBuilder("migrationJob", jobRepository)
                .start(step1)
                .build();
    }

    @Bean
    public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("step1", jobRepository)
                .<User, User>chunk(10, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(writer())
                .build();
    }
}
