package com.practice.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.practice.entity.Student;
import com.practice.repository.StudentRepository;

import jakarta.annotation.PostConstruct;

@Service
public class StudentService {

	private StudentRepository studentRepo;
	
	// constructor injection
	public StudentService(StudentRepository repo) {
		this.studentRepo = repo;
	}
	
	@PostConstruct
	public void service() {
		
		//+++++++++++++++++ findBy +++++++++++++++++++
		
//		List<Student> list = studentRepo.findByCity("Patna");	
		
		
//		List<Student> list = studentRepo.findByFeeGreaterThan(450);
		
		
		// ++++++++++++++ sorting +++++++++++++++++++++
		
		
//		List<Student> list = studentRepo.findAll(Sort.by("name").ascending());
		
//		List<Student> list = studentRepo.findByCity("Patna",Sort.by("name").ascending());
		
		
		//++++++++++++  Pagination  ++++++++++++++++++
		
		int pageNumber = 1;
		int pageSize = 5;
		
		PageRequest request = PageRequest.of(pageNumber, pageSize);
		Page<Student> page = studentRepo.findAll(request);
//		List<Student> list = page.getContent();
		
		
		// +++++++++++++++  Custom Queries  ++++++++++++
		
		
		//List<Student> list = studentRepo.getAllStudent();
		
//		List<Student> list = studentRepo.getAllStudentByCity("Patna");
		
		List<Object[]> list2 = studentRepo.getIdAndNameByCity("Patna");
		
		list2.forEach(obj -> {
			System.out.println( obj[0] + "  |" + obj[1]	); 
		});
		
//		list.forEach(student -> {
//			System.out.println(student.getId() + " | "+
//							student.getName() + "  | "+
//							student.getCity() + "  | "+
//							student.getCourse() + "  | " +
//							student.getEmail() + "  | "+
//							student.getAge() + "  | "+
//							student.getFee()
//					);
//		});
	}
	
	
}

