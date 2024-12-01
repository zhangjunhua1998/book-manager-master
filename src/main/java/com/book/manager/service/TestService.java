package com.book.manager.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class TestService {

    @Async("taskExecutor")
    public void printForOne() {
        for (int i = 0; i < 10000; i++) {
            System.out.println("i = " + i);
        }
    }

    @Async("taskExecutor")
    public void printForTwo() {
        for (int j = 0; j < 10000; j++) {
            System.out.println("j = " + j);
        }
    }
}
