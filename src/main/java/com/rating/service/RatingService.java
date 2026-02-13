package com.rating.service;

import java.util.List;

import com.rating.entity.Rating;

public interface RatingService 
{
   //create
	Rating create(Rating rating);
	
	//get all rating
	List<Rating> getallrating();
	
	//get all by userid
	List<Rating> getratingbyuserid(String userid);
	
	//get all by hotel
	List<Rating> getratingbyhotelid(String hotelid);
}
