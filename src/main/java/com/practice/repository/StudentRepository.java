package com.practice.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.practice.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

	
	// findByXXX methods 
	
	public List<Student> findByCity(String city);
	
	public List<Student> findByCourse(String course);
	
	
	public List<Student> findByFeeGreaterThan(double fee);
	
	// findByXXX with sorting
	public List<Student> findByCity(String city, Sort sort);
	
	
	//        custom queries
	
	@Query(value = "From Student")
	public List<Student> getAllStudent();
	
	
	@Query(value = "From Student where city = :cname")
	public List<Student> getAllStudentByCity(String cname);
	
	@Query("Select s.id, s.name FROM Student s where s.city = :cname")
	public List<Object[]> getIdAndNameByCity(String cname);
	
	
	
	
}
