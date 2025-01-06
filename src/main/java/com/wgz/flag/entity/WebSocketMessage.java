package com.wgz.flag.entity;

import lombok.Data;

@Data
public class WebSocketMessage {
    private String type;
    private Object data;
}