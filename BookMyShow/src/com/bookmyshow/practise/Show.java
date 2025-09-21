package com.bookmyshow.practise;

public class Show {
	//showId, movie, cinema, startTime, availableSeats
	
	private int showId; 
	private int startTime; 
	private int availableSeats;
	
	//composition
	private Movie movie; 
	private Cinema cinema;
	public Show(int showId, int startTime, int availableSeats, Movie movie, Cinema cinema) {
		super();
		this.showId = showId;
		this.startTime = startTime;
		this.availableSeats = availableSeats;
		this.movie = movie;
		this.cinema = cinema;
	}
	
	// Getters & setters 
	public int getShowId() {
		return showId;
	}
	public void setShowId(int showId) {
		this.showId = showId;
	}
	public int getStartTime() {
		return startTime;
	}
	public void setStartTime(int startTime) {
		this.startTime = startTime;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public Movie getMovie() {
		return movie;
	}
	public void setMovie(Movie movie) {
		this.movie = movie;
	}
	public Cinema getCinema() {
		return cinema;
	}
	public void setCinema(Cinema cinema) {
		this.cinema = cinema;
	} 
	
	
}
