package com.example.restaurantservertest.Exception;

import lombok.Getter;

@Getter
public class InvalidPageException extends Exception {
    private String pageURL;

    public InvalidPageException(String url) {
        super(url);
        this.pageURL = url;
    }
}
