package com.p3.runner;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.p3.entity.CitizenPlan;
import com.p3.repo.CitizenPlanRepo;

@Component
public class DataLoader implements ApplicationRunner {

    @Autowired
    private CitizenPlanRepo repo;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        System.out.println("DataLoader is executing...");

        repo.deleteAll();

        CitizenPlan p1 = new CitizenPlan(
                "John",
                9823456786L,
                "Male",
                "john123@gmail.com",
                1234L,
                "Cash",
                "Approved",
                LocalDate.now(),
                LocalDate.now().plusMonths(5));

        CitizenPlan p2 = new CitizenPlan(
                "Riya",
                9876543892L,
                "Female",
                "riya123@gmail.com",
                4321L,
                "Cash",
                "Denied",
                null,
                null);

        CitizenPlan p3 = new CitizenPlan(
                "Siya",
                8382748953L,
                "Female",
                "siya123@gmail.com",
                5643L,
                "Food",
                "Approved",
                LocalDate.now(),
                LocalDate.now().plusMonths(3));

        CitizenPlan p4 = new CitizenPlan(
                "Raman",
                9876545678L,
                "Male",
                "raman123@gmail.com",
                5632L,
                "Food",
                "Denied",
                null,
                null);

        CitizenPlan p5 = new CitizenPlan(
                "Sunita",
                8765478943L,
                "Female",
                "sunita123@gmail.com",
                4325L,
                "Medical",
                "Approved",
                LocalDate.now(),
                LocalDate.now().plusMonths(2));

        CitizenPlan p6 = new CitizenPlan(
                "Amy",
                9773829393L,
                "Male",
                "amy123@gmail.com",
                4673L,
                "Medical",
                "Denied",
                null,
                null);

        List<CitizenPlan> records = Arrays.asList(p1, p2, p3, p4, p5, p6);

        repo.saveAll(records);

        System.out.println("Data Inserted Successfully...");

        repo.findAll().forEach(System.out::println);
    }
}