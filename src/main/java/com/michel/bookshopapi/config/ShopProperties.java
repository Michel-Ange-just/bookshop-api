package com.michel.bookshopapi.config;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "shop")
public record ShopProperties(
    String name,
    String currency,
    int maxItemsPerOrder,
    int defaultPageSize,
    Duration unpaidOrderTimeOut,
    IsbnApi isbnApi) {

  public record IsbnApi(String baseUrl, Duration timeOut) {}
}
