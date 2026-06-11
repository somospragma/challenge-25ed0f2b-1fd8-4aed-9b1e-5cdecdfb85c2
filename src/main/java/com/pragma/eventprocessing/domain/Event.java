package com.pragma.eventprocessing.domain;

import lombok.Data;

@Data
public class Event {
    private String id;
    private String source;
    private String type;
    private String data;
}