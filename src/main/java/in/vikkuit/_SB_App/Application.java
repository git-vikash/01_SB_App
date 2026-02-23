package in.vikkuit._SB_App;

import org.springframework.boot.Banner.Mode;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		
		SpringApplication.run(Application.class, args);
		
		
		//new SpringApplicationBuilder(Application.class).bannerMode(Mode.OFF).run(args); // to remove banner
	}

}
