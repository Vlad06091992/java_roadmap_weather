package io.roadmap.weather_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;

import java.net.http.HttpClient;

@SpringBootApplication
public class WeatherAppApplication {
//    RestTemplate restTemplate = new RestTemplate();
//    HttpClient httpClient = new HttpClient();
	public static void main(String[] args) {
		SpringApplication.run(WeatherAppApplication.class, args);
	}

}
