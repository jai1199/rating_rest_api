package com.rating.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rating.entity.Rating;

public interface RatingRepository extends JpaRepository<Rating,String>
{
   //custom finder method //create when not getting option on service class
	List<Rating> findByUserid(String userid);
	List<Rating> findByHotelid(String hotelid);
}
