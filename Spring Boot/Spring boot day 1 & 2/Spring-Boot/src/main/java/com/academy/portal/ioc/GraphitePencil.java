package com.academy.portal.ioc;

import org.springframework.stereotype.Component;

@Component("graphitePencil")
public class GraphitePencil implements WritingInstrument {

    @Override
    public String writeNote() {
        String message = "Drafting exam notes with a Graphite Pencil";
        System.out.println(message);
        return message;
    }
}
