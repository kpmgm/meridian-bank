package com.kevinpernia.meridianbank;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Info", description = "Returns information about the application")
public class InfoController {
    private final AppInfoProperties appInfoProperties;

    public InfoController(AppInfoProperties appInfoProperties) {
        this.appInfoProperties = appInfoProperties;
    }

    @GetMapping("/info")
    public AppInfoProperties getAppInfoProperties() {
        return appInfoProperties;
    }
}
