package com.bookmyshow.practise;

import java.util.List;

public class City {
	//•	City → cityId, cityName, List<Cinema> cinemas
	private int cityId; 
	private String cityName;
	private List<Cinema> cinemas; //Aggregation
	
	public City(int cityId, String cityName, List<Cinema> cinemas) {
		super();
		this.cityId = cityId;
		this.cityName = cityName;
		this.cinemas = cinemas;
	}

	public int getCityId() {
		return cityId;
	}

	public void setCityId(int cityId) {
		this.cityId = cityId;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public List<Cinema> getCinemas() {
		return cinemas;
	}

	public void setCinemas(List<Cinema> cinemas) {
		this.cinemas = cinemas;
	} 
	
	
}
