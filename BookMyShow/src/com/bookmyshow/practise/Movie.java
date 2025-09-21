package com.bookmyshow.practise;

public class Movie {
	//movieId, title, duration, language
	
	private int movieId; 
	private String title; 
	private int duration; 
	private String language;
	
	public Movie(int movieId, String title, int duration, String language) {
		super();
		this.movieId = movieId;
		this.title = title;
		this.duration = duration;
		this.language = language;
	}

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	} 
	
	
}
