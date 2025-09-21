package com.bookmyshow.practise;

import java.util.ArrayList;
import java.util.List;

public class MovieService {
	private List<City> cities = new ArrayList<>();

	public void addCity(City c) {
		cities.add(c);
	}

	public List<Movie> listMoviesByCity(String cityName) {
		for (City c : cities) {
			if (c.getCityName().equalsIgnoreCase(cityName)) {
				List<Movie> movies = new ArrayList<>();
				for (Cinema cin : c.getCinemas()) {
					for (Show s : cin.getShows()) {
						if (!movies.contains(s.getMovie()))
							movies.add(s.getMovie());
					}
				}
				return movies;
			}
		}
		return new ArrayList<>();
	}

	public List<Show> displayAvailableShows(String movieTitle, String cityName) {
		for (City c : cities) {
			if (c.getCityName().equalsIgnoreCase(cityName)) {
				List<Show> result = new ArrayList<>();
				for (Cinema cin : c.getCinemas()) {
					for (Show s : cin.getShows()) {
						if (s.getMovie().getTitle().equalsIgnoreCase(movieTitle)) {
							result.add(s);
						}
					}
				}
				return result;
			}
		}
		return new ArrayList<>();
	}
}