package com.michel.bookshopapi.service;

import com.michel.bookshopapi.config.ShopProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Getter
public class InfoService {
  private final ShopProperties shopProperties;
}
