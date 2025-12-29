package ma.education.ms_interface;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;

@SpringBootApplication
@EnableFeignClients
public class MsInterfaceApplication {
	public static void main(String[] args) {
		SpringApplication.run(MsInterfaceApplication.class, args);
	}
}
