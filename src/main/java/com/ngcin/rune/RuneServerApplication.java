package com.ngcin.rune;

import com.ngcin.ems.mapper.EnableDataMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableDataMapper
@SpringBootApplication
public class RuneServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(RuneServerApplication.class, args);
	}

}
