package com.michel.bookshopapi.service;

import com.michel.bookshopapi.config.ShopProperties;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Getter
public class InfoService {
  private final ShopProperties shopProperties;
}
