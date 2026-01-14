package org.aleena.contestlab.data;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class SavesConfig {
    @Value("${data.root.path}")
    private String rootPathInternal;

    @Getter
    private Path rootPath;

    @PostConstruct
    public void init() {
        this.rootPath = Paths.get(rootPathInternal);
    }
}
