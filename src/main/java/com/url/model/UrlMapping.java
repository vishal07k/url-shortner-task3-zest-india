package com.url.model;

import lombok.Data;

@Data
public class UrlMapping {
    private String longCode;
    private String shortCode;

    public UrlMapping(String longCode, String shortCode){
        this.longCode = longCode;
        this.shortCode = shortCode;
    }
}
