package com.serf.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.serf.adapters.IDataAdapter;
import com.serf.adapters.CsvAdapter;

@Configuration
public class AppConfig {

    @Bean
    public IDataAdapter dataAdapter() {
        return new CsvAdapter();
    }
}

