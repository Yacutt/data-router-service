package ru.bmstu.datarouter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {
		DataSourceAutoConfiguration.class
})
public class DataRouterApplication {

	public static void main(String[] args) {
		SpringApplication.run(DataRouterApplication.class, args);
	}

}
