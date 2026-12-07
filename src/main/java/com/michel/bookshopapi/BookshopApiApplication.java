package com.michel.bookshopapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class BookshopApiApplication {

  public static void main(String[] args) {
    SpringApplication.run(BookshopApiApplication.class, args);
  }
}
