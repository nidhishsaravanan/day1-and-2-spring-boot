package com.academy.portal.ioc;

import org.springframework.stereotype.Component;

@Component("fountainPen")
public class FountainPen implements WritingInstrument {

    public FountainPen() {
        System.out.println("FountainPen bean initialized");
    }

    @Override
    public String writeNote() {
        String message = "Writing exam answers with a Fountain Pen";
        System.out.println(message);
        return message;
    }
}
