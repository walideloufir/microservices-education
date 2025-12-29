package ma.education.ms_cours;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableFeignClients
public class MsCoursApplication {
	public static void main(String[] args) {
		SpringApplication.run(MsCoursApplication.class, args);
	}
}
