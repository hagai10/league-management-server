package com.ashcollege.utils;


public class Constants {
    public static final String DB_USERNAME = System.getenv().getOrDefault("DB_USERNAME", "root");
    public static final String DB_PASSWORD = System.getenv("DB_PASSWORD");
}
