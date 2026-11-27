package com.academy.portal.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Trainee {

    @JsonProperty("rno")
    @JsonAlias("rollNumber")
    private int rollNumber;

    @JsonProperty("name")
    @JsonAlias("fullName")
    private String fullName;

    @JsonProperty("tech")
    @JsonAlias("track")
    private String track;
}
