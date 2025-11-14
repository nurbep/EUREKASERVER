package talentai.com.eurekasever.talentai_eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class TalentaiEurekaserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(TalentaiEurekaserverApplication.class, args);
	}

}
