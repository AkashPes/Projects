package com.bookmyshow.practise;

import java.util.List;

public class Cinema {
	//•	Cinema → cinemaId, cinemaName, List<Show> shows
	
	private int cinemaId;
	private String cinemaName; 
	private List<Show> shows;
	
	public Cinema(int cinemaId, String cinemaName, List<Show> shows) {
		super();
		this.cinemaId = cinemaId;
		this.cinemaName = cinemaName;
		this.shows = shows;
	}

	public int getCinemaId() {
		return cinemaId;
	}

	public void setCinemaId(int cinemaId) {
		this.cinemaId = cinemaId;
	}

	public String getCinemaName() {
		return cinemaName;
	}

	public void setCinemaName(String cinemaName) {
		this.cinemaName = cinemaName;
	}

	public List<Show> getShows() {
		return shows;
	}

	public void setShows(List<Show> shows) {
		this.shows = shows;
	} 
	
}
