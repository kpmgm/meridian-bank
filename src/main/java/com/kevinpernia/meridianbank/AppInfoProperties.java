package com.kevinpernia.meridianbank;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public record AppInfoProperties(String environment, String version) {
}
