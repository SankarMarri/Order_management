package OrderManagement.og;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.kafka.annotation.EnableKafka;
@EnableKafka
@SpringBootApplication
@ComponentScan(basePackages = "OrderManagement.og")
public class OgApplication {

	public static void main(String[] args) {
		SpringApplication.run(OgApplication.class, args);
	}

}
