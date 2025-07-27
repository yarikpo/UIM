package com.uim.map.area.config;

import com.uim.map.area.domain.core.service.AreaService;
import com.uim.map.config.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class AreaConfig {

  @Bean
  public AreaService areaService(SecurityUtils securityUtils) {
    return new AreaService(securityUtils);
  }
}
