package com.xyzgaming.JobAppSpringReact2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.xyzgaming.JobAppSpringReact2.model.JobPost;
import com.xyzgaming.JobAppSpringReact2.service.JobService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobController {

	JobService service;

	@GetMapping("jobposts")
	public List<JobPost> getAllJobs() {
		return service.getAllJobs();
	}

	@PostMapping("jobpost")
	public String addJob(@RequestBody JobPost jobPost) {
		service.addJob(jobPost);
		return "success";
	}

	@GetMapping("jobpost/{id}")
	public JobPost getJob(@PathVariable int id) {
		return service.getJob(id);
	}

	@PutMapping("jobpost")
	public String updateJob(@RequestBody JobPost jobPost) {
		service.updateJob(jobPost);
		return "Success";
	}

	@DeleteMapping("jobpost/{postId}")
	public String deleteJob(@PathVariable("postId") int postId) {
		service.deleteJob(postId);
		return "deleted";
	}

	@GetMapping("load")
	public String load() {
		service.load();
		return "Success";
	}

	@GetMapping("jobpost/keyword/{keyword}")
	public List<JobPost> searchByKeyword(@PathVariable String keyword) {
		return service.searchByKeyword(keyword);
	}

	public JobService getService() {
		return service;
	}

	@Autowired
	public void setService(JobService service) {
		this.service = service;
	}

}
