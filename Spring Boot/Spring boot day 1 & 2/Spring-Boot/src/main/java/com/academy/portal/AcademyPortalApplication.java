package com.academy.portal;

import com.academy.portal.ioc.ExamCandidate;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class AcademyPortalApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(AcademyPortalApplication.class, args);
        ExamCandidate candidate = context.getBean(ExamCandidate.class);
        candidate.takeExam();
    }
}
