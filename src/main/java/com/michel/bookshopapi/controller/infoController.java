package com.michel.bookshopapi.controller;

import com.michel.bookshopapi.config.ShopProperties;
import com.michel.bookshopapi.service.InfoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api")
@AllArgsConstructor
public class infoController {
  private final InfoService infoService;

  @GetMapping("/info")
  public ShopProperties getShopProperties() {
    return infoService.getShopProperties();
  }
}
