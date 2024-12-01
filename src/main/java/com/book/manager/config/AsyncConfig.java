package com.book.manager.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@EnableAsync  // 启用异步支持
public class AsyncConfig {

    @Bean(name = "taskExecutor")
    public ThreadPoolTaskExecutor threadPoolTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5);  // 设置核心线程池大小
        executor.setMaxPoolSize(10);  // 设置最大线程池大小
        executor.setQueueCapacity(25);  // 设置队列容量
        executor.setThreadNamePrefix("Async-");  // 设置线程名称前缀
        executor.initialize();
        return executor;
    }
}