package com.github;

import java.util.ArrayList;
import java.util.List;

public class SUT {
    private String name;
    private boolean verified = false;
    private List<Job> jobs = new ArrayList<>();
    private Job currentJob;

    public SUT() {
        this.name = "Default SUT";
    }

    public SUT(String name) {
        this.name = name;
    }

    public String hello() {
        return "Hello";
    }

    public String talk() {
        return "How are you?";
    }

    public String bye() {
        return "Bye";
    }

    public boolean canReceiveRegularWork() {
        return true;
    }

    public boolean canReceiveAdditionalWork() {
        return false;
    }

    public void close() {
        // 模拟关闭资源
        System.out.println(name + " closed");
    }

    public String getName() {
        return name;
    }
    
    // 添加验证相关方法
    public void verify() {
        this.verified = true;
    }
    
    public boolean isVerified() {
        return verified;
    }
    
    public String getSystemName() {
        return name;
    }
    
    // 添加作业处理相关方法
    public void addJob(Job job) {
        jobs.add(job);
    }
    
    public void run() throws NoJobException {
        if (jobs.isEmpty()) {
            throw new NoJobException("No jobs on the execution list!");
        }
        // 模拟运行
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public void run(int millis) throws NoJobException {
        if (jobs.isEmpty()) {
            throw new NoJobException("No jobs on the execution list!");
        }
        // 模拟运行指定时间
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public void run(Job job) {
        this.currentJob = job;
        jobs.add(job);
    }
    
    public Job getCurrentJob() {
        return currentJob;
    }
    
    public boolean hasJobToRun() {
        return !jobs.isEmpty();
    }
}