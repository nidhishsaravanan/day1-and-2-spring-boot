package com.academy.portal.ioc;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ExamCandidate {

    private final WritingInstrument writingInstrument;

    public ExamCandidate(@Qualifier("fountainPen") WritingInstrument writingInstrument) {
        this.writingInstrument = writingInstrument;
    }

    public void prepareSession() {
        System.out.println("Candidate is preparing for the assessment");
    }

    public String takeExam() {
        return writingInstrument.writeNote();
    }
}
