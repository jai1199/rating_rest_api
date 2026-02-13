package com.rating.comtroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rating.entity.Rating;
import com.rating.service.RatingService;

@RestController
public class RatingController 
{
	@Autowired
  private RatingService service;
	//create rating
	@PostMapping("/rating")
	public ResponseEntity<Rating> create(@RequestBody Rating rating)
	{
		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(rating));
	}
	//get all
	@GetMapping("/rating")
	public ResponseEntity<List<Rating>> getallrating()
	{
		return ResponseEntity.ok(service.getallrating());
	}
	//get all rating by userid
	@GetMapping("/rating/{userid}")
	public ResponseEntity<List<Rating>> getratingbyuserid(@PathVariable ("userid") String id)
	{
		return ResponseEntity.ok(service.getratingbyuserid(id));
	}
	//get all rating by hotelid
	@GetMapping("/rating/{hotelid}")
	public ResponseEntity<List<Rating>> getratingbyhotelid(@PathVariable ("hotelid") String hid)
	{
		return ResponseEntity.ok(service.getratingbyhotelid(hid));
	}
}
