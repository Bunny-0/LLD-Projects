package com.example.LLD;

import com.example.LLD.Entity.City;
import com.example.LLD.Entity.Theater;
import com.example.LLD.Exception.CityNotFoundException;
import com.example.LLD.controller.cityController;
import com.example.LLD.controller.theaterController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LldProjectsApplication {

	static cityController city;
	static theaterController theater;

	public LldProjectsApplication(cityController cityController, theaterController theaterController) {
		this.city = cityController;
		this.theater= theaterController;
	}

	public static void main(String[] args) throws CityNotFoundException {
		SpringApplication.run(LldProjectsApplication.class, args);

		City res=city.createCity("New Delhi",10001);
		System.out.println(res.toString());
		Theater res1=theater.createTheater("PVR","NEW DELHI  ",1);
		Theater res2=theater.createTheater("EYELEX","MULTINEW DELHI  ",1);
		System.out.println(res1.toString());

	}

}
