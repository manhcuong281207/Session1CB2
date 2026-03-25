package com.example.edu.service;

import com.example.edu.model.Calculate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Demo {
    @Bean // tạo một bean ở demo
    public Calculate calculate() {
        return new Calculate();
    }
//    các đối tượng được framework khởi tạo và quản lý đuợc gọi là vác bean
//    mẫu thiết kế: DI - Dependencies Injection

    public void print() {

    }
}
