package ERMS.Project.ERMS.Project;

import ERMS.Project.ERMS.Project.jwt.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationContextFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class ErmsProjectApplication  {
	@Autowired
    static ApplicationContext applicationContext;
	public static void main(String[] args) {
		SpringApplication.run(ErmsProjectApplication.class, args);


	}
	@Bean
	CommandLineRunner checkBeans(ApplicationContext ctx) {
		return args -> {
			System.out.println("JwtAuthFilter Beans: " + Arrays.toString(ctx.getBeanNamesForType(JwtAuthFilter.class)));
		};
	}




}
