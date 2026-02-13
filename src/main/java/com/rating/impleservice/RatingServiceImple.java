package com.rating.impleservice;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rating.entity.Rating;
import com.rating.repository.RatingRepository;
import com.rating.service.RatingService;
@Service
public class RatingServiceImple implements RatingService
{
	@Autowired
    private RatingRepository repository;
	
	@Override
	public Rating create(Rating rating)
	{
		String rate = UUID.randomUUID().toString();
		rating.setRatingid(rate);
		return repository.save(rating);
	}

	@Override
	public List<Rating> getallrating() {
		return repository.findAll();
	}

	@Override
	public List<Rating> getratingbyuserid(String userid) {
		return repository.findByUserid(userid);
	}

	@Override
	public List<Rating> getratingbyhotelid(String hotelid) {
	    return repository.findByHotelid(hotelid);
	}

}
