package com.xyzgaming.JobAppSpringReact2.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.xyzgaming.JobAppSpringReact2.dao.JobRepo;
import com.xyzgaming.JobAppSpringReact2.model.JobPost;

@Service
public class JobService {

	List<JobPost> jobs = new ArrayList<>(List.of(
			new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
					List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),
			new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3,
					List.of("HTML", "CSS", "JavaScript", "React")),
			new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
					List.of("Python", "Machine Learning", "Data Analysis")),
			new JobPost(4, "Network Engineer",
					"Design and implement computer networks for efficient data communication", 5,
					List.of("Networking", "Cisco", "Routing", "Switching")),
			new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3,
					List.of("iOS Development", "Android Development", "Mobile App"))));

	private JobRepo jobRepo;

	public void addJob(JobPost jobPost) {
		jobRepo.save(jobPost);
	}

	public List<JobPost> getAllJobs() {
		return jobRepo.findAll();
	}

	public JobPost getJob(int postId) {

		Optional<JobPost> jp = jobRepo.findById(postId);
		return jp.get();
	}

	public void updateJob(JobPost jobPost) {
		jobRepo.save(jobPost);
	}

	public void deleteJob(int id) {
		jobRepo.deleteById(id);
	}

	public void load() {
		jobRepo.saveAll(jobs);

	}

	public List<JobPost> searchByKeyword(String keyWord) {
		return jobRepo.findByPostProfileContainingOrPostDescContaining(keyWord, keyWord);
	}

	public JobRepo getJobRepo() {
		return jobRepo;
	}

	@Autowired
	public void setJobRepo(JobRepo jobRepo) {
		this.jobRepo = jobRepo;
	}

}
