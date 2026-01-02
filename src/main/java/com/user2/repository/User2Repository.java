package com.user2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import com.user2.model.User2;
@Repository
public interface User2Repository extends JpaRepository<User2,Long> {
User2 findByEmail(String email);
	
	
	@Query(value= "select * from user2 where email=?1 and password=?2",nativeQuery = true )
	User2 getUserByEmailAndPassword(String email, String password);

	
}
